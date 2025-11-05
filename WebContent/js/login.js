/* Copyright (c) 2018 Synology Inc. All rights reserved. */

var SYNOSSOLOGIN=(function(){
	function a(j){
		return decodeURIComponent((new RegExp("[?|&]"+j+"=([^&;]+?)(&|#|;|$)").exec(location.search)||[undefined,""])[1].replace(/\+/g,"%20"))||null}
	
		function g(j){var k=_sso("login","error_cantlogin");
				if(!j||!j.code){return k}switch(j.code){
					case 401:k=_sso("login","error_expired");break;
					case 402:k=_sso("login","error_noprivilege").replace("_DISKSTATION_","SSO Server");break;
					case 404:k=_sso("login","error_otp_failed");break;
					case 407:k=_sso("login","error_max_tries");break;case 408:k=_sso("login","error_pwd_expired");break;
					case 409:case 410:location.href=Ext.urlAppend(j.errors.redirect_url,Ext.urlEncode({callback_url:location.href}));
					k="";break;
					case 411:k=_sso("login","error_account_locked");break;default:break}return k}
		
		var e=window.encodeURIComponent;var b=location.protocol+"//"+location.host;
		var f=a("app_id");
		
		function i(){document.getElementById("login-status").innerHTML="";
		document.getElementById("username-field").style.display="none";
		document.getElementById("hr-username-password").style.display="none";
		document.getElementById("password-field").style.display="none";
		document.getElementById("otpcode-field").style.display="";
		document.getElementById("otpcode").focus()}
		
		function h(l,j,k){c(function(o){if("ajax_false"===o.success){return}
		if(!o.success){document.getElementById("login-status").innerHTML=_sso("error","error_unknown_desc");return}
		
		var q=g;var t=o.data;var n;var s;n="account="+encodeURIComponent(l);
		n+="&passwd="+encodeURIComponent(j);
		
		SYNO.Encryption.CipherKey=t.cipherkey;SYNO.Encryption.RSAModulus=t.public_key;
		SYNO.Encryption.CipherToken=t.ciphertoken;SYNO.Encryption.TimeBias=t.server_time-Math.floor(+new Date()/1000);s=SYNO.Encryption.EncryptParam(n,t.ciphertoken);
		var m=b+"/webapi/auth.cgi?api=SYNO.API.Auth&version=6&method=login";if(k!==""){m+="&otp_code="+k}m+="&session=synosso&"+t.cipherkey+"="+e(s);
		var r=function(u){if("ajax_false"===u.success){return}if(false===u.success){
			document.getElementById("login-button").disabled=false;
			document.getElementById("login-status").innerHTML=q(u.error);return}
		location.reload()};
		
		var p=function(v){if("ajax_false"===v.success){return}if(false===v.success){if(v.error.code===403){i();
		document.getElementById("login-button").disabled=false;return}
		
		document.getElementById("login-button").disabled=false;
		document.getElementById("login-status").innerHTML=q(v.error);return}var u=b+"/webapi/entry.cgi"+location.search;u+="&api=SYNO.SSO.Backend.Session&version=1&method=set";u+='&app_id="'+f+'"';d(u,r)};d(m,p)})}
		
		var d=(function(){var j;if(window.XMLHttpRequest){j=new XMLHttpRequest()}else{j=new ActiveXObject("Microsoft.XMLHTTP")}return function(k,l){j.onreadystatechange=function(){if(4==j.readyState&&200==j.status){
			var m=JSON.parse(j.responseText);l(m)}else{l({success:"ajax_false"})}};
			j.open("GET",k,true);j.send()}}());
		
		function c(k){var j=b+"/webapi/encryption.cgi?format=module&api=SYNO.API.Encryption&method=getinfo&version=1&app_id="+f;
		d(j,k)}return{login:h}})();

var SYNO=window.SYNO||{};SYNO.Encryption=SYNO.Encryption||{};SYNO.Encryption.CipherKey="";SYNO.Encryption.RSAModulus="";SYNO.Encryption.CipherToken="";SYNO.Encryption.TimeBias=0;SYNO.Encryption.EncryptParam=function(f,a){var b,e,d;d=f;if(!SYNO.Encryption.CipherKey||!SYNO.Encryption.RSAModulus||!SYNO.Encryption.CipherToken){return f}b=new SYNO.Encryption.RSA();b.setPublic(SYNO.Encryption.RSAModulus,"10001");
var c=Math.floor(+new Date()/1000)+SYNO.Encryption.TimeBias;f+="&"+a+"="+c;e=b.encrypt(f);if(!e){return d}return SYNO.Encryption.Base64.hex2b64(e)};SYNO=window.SYNO||{};SYNO.Encryption=SYNO.Encryption||{};
SYNO.Encryption.SecureRandom=(function(){function g(){this.i=0;this.j=0;this.S=[]}function l(s){var r,p,q;for(r=0;r<256;++r){this.S[r]=r}p=0;for(r=0;r<256;++r){p=(p+this.S[r]+s[r%s.length])&255;q=this.S[r];this.S[r]=this.S[p];this.S[p]=q}this.i=0;this.j=0}function d(){var p;this.i=(this.i+1)&255;this.j=(this.j+this.S[this.i])&255;p=this.S[this.i];this.S[this.i]=this.S[this.j];this.S[this.j]=p;return this.S[(p+this.S[this.i])&255]}g.prototype.init=l;
g.prototype.next=d;function j(){return new g()}var m=256;var k;var b;var f;function h(p){b[f++]^=p&255;b[f++]^=(p>>8)&255;b[f++]^=(p>>16)&255;b[f++]^=(p>>24)&255;if(f>=m){f-=m}}function o(){h(new Date().getTime())}if(null===b||undefined===b){b=[];f=0;var n;
if(navigator.appName=="Netscape"&&navigator.appVersion<"5"&&window.crypto){var i=window.crypto.random(32);
for(n=0;n<i.length;++n){b[f++]=i.charCodeAt(n)&255}}while(f<m){n=Math.floor(65536*Math.random());b[f++]=n>>>8;b[f++]=n&255}f=0;o()}function c(){if(null===k||undefined===k){o();k=j();k.init(b);
for(f=0;f<b.length;++f){b[f]=0}f=0}return k.next()}function e(q){var p;for(p=0;p<q.length;++p){q[p]=c()}}function a(){}a.prototype.nextBytes=e;a.rng_seed_time=o;return a})();SYNO=window.SYNO||{};SYNO.Encryption=SYNO.Encryption||{};
SYNO.Encryption.RSA=(function(){function b(h,g){return new SYNO.Encryption.BigInteger(h,g)}function a(k,o){if(o<k.length+11){return null}var m=[];var j=k.length-1;while(j>=0&&o>0){var l=k.charCodeAt(j--);if(l<128){m[--o]=l}else{if((l>127)&&(l<2048)){m[--o]=(l&63)|128;m[--o]=(l>>6)|192}else{m[--o]=(l&63)|128;m[--o]=((l>>6)&63)|128;m[--o]=(l>>12)|224}}}m[--o]=0;
var h=new SYNO.Encryption.SecureRandom();var g=[];while(o>2){g[0]=0;while(g[0]===0){h.nextBytes(g)}m[--o]=g[0]}m[--o]=2;m[--o]=0;return new SYNO.Encryption.BigInteger(m)}function d(){this.n=null;this.e=0;this.d=null;this.p=null;this.q=null;this.dmp1=null;this.dmq1=null;this.coeff=null}function e(h,g){if(null!==h&&undefined!==h&&null!==g&&undefined!==g&&h.length>0&&g.length>0){this.n=b(h,16);this.e=parseInt(g,16)}else{}}function f(g){return g.modPowInt(this.e,this.n)}function c(j){var g=a(j,(this.n.bitLength()+7)>>3);if(null===g||undefined===g){return null}var k=this.doPublic(g);
if(null===k||undefined===k){return null}var i=k.toString(16);if((i.length&1)===0){return i}else{return"0"+i}}d.prototype.doPublic=f;d.prototype.setPublic=e;
d.prototype.encrypt=c;return d})();SYNO=window.SYNO||{};SYNO.Encryption=SYNO.Encryption||{};SYNO.Encryption.BigInteger=(function(){var G;var Y=244837814094590;var f=((Y&16777215)==15715070);

function d(aa,Z,ab){if(null!==aa&&undefined!==aa){if("number"==typeof aa){this.fromNumber(aa,Z,ab)}else{if((null===Z||undefined===Z)&&"string"!=typeof aa){this.fromString(aa,256)}else{this.fromString(aa,Z)}}}}function l(){return new d(null)}function K(ad,Z,aa,ac,af,ae){while(--ae>=0){var ab=Z*this[ad++]+aa[ac]+af;af=Math.floor(ab/67108864);aa[ac++]=ab&67108863}return af}function J(ad,ai,aj,ac,ag,Z){var af=ai&32767,ah=ai>>15;
while(--Z>=0){var ab=this[ad]&32767;var ae=this[ad++]>>15;var aa=ah*ab+ae*af;ab=af*ab+((aa&32767)<<15)+aj[ac]+(ag&1073741823);ag=(ab>>>30)+(aa>>>15)+ah*ae+(ag>>>30);aj[ac++]=ab&1073741823}return ag}function I(ad,ai,aj,ac,ag,Z){var af=ai&16383,ah=ai>>14;while(--Z>=0){var ab=this[ad]&16383;var ae=this[ad++]>>14;
var aa=ah*ab+ae*af;ab=af*ab+((aa&16383)<<14)+aj[ac]+ag;ag=(ab>>28)+(aa>>14)+ah*ae;aj[ac++]=ab&268435455}return ag}if(f&&(navigator.appName=="Microsoft Internet Explorer")){d.prototype.am=J;G=30}else{if(f&&(navigator.appName!="Netscape")){d.prototype.am=K;G=26}else{d.prototype.am=I;G=28}}d.prototype.DB=G;d.prototype.DM=((1<<G)-1);d.prototype.DV=(1<<G);
var m=52;d.prototype.FV=Math.pow(2,m);d.prototype.F1=m-G;d.prototype.F2=2*G-m;var t="0123456789abcdefghijklmnopqrstuvwxyz";var x=[];
var D,o;D="0".charCodeAt(0);for(o=0;o<=9;++o){x[D++]=o}D="a".charCodeAt(0);for(o=10;o<36;++o){x[D++]=o}D="A".charCodeAt(0);for(o=10;o<36;++o){x[D++]=o}function B(aa,Z){var ab=x[aa.charCodeAt(Z)];return(null===ab||undefined===ab)?-1:ab}function n(aa){for(var Z=this.t-1;Z>=0;--Z){aa[Z]=this[Z]}aa.t=this.t;aa.s=this.s}function Q(Z){this.t=1;this.s=(Z<0)?-1:0;if(Z>0){this[0]=Z}else{if(Z<-1){this[0]=Z+this.DV}else{this.t=0}}}function b(Z){var aa=l();aa.fromInt(Z);return aa}function L(af,aa){var ac;if(aa==16){ac=4}else{if(aa==8){ac=3}else{if(aa==256){ac=8}else{if(aa==2){ac=1}else{if(aa==32){ac=5}else{if(aa==4){ac=2}else{this.fromRadix(af,aa);return}}}}}}this.t=0;
this.s=0;var ae=af.length,ab=false,ad=0;while(--ae>=0){var Z=(ac==8)?af[ae]&255:B(af,ae);if(Z<0){if(af.charAt(ae)=="-"){ab=true}continue}ab=false;
if(ad===0){this[this.t++]=Z}else{if(ad+ac>this.DB){this[this.t-1]|=(Z&((1<<(this.DB-ad))-1))<<ad;this[this.t++]=(Z>>(this.DB-ad))}else{this[this.t-1]|=Z<<ad}}ad+=ac;
if(ad>=this.DB){ad-=this.DB}}if(ac==8&&(af[0]&128)!==0){this.s=-1;if(ad>0){this[this.t-1]|=((1<<(this.DB-ad))-1)<<ad}}this.clamp();if(ab){d.ZERO.subTo(this,this)}}function O(){var Z=this.s&this.DM;while(this.t>0&&this[this.t-1]==Z){--this.t}}function w(Z){return t.charAt(Z)}function S(aa){if(this.s<0){return"-"+this.negate().toString(aa)}var ab;if(aa==16){ab=4}else{if(aa==8){ab=3}else{if(aa==2){ab=1}else{if(aa==32){ab=5}else{if(aa==4){ab=2}else{return this.toRadix(aa)}}}}}var ad=(1<<ab)-1,ag,Z=false,ae="",ac=this.t;
var af=this.DB-(ac*this.DB)%ab;if(ac-->0){if(af<this.DB&&(ag=this[ac]>>af)>0){Z=true;ae=w(ag)}while(ac>=0){if(af<ab){ag=(this[ac]&((1<<af)-1))<<(ab-af);ag|=this[--ac]>>(af+=this.DB-ab)}else{ag=(this[ac]>>(af-=ab))&ad;if(af<=0){af+=this.DB;--ac}}if(ag>0){Z=true}if(Z){ae+=w(ag)}}}return Z?ae:"0"}function M(){var Z=l();
d.ZERO.subTo(this,Z);return Z}function F(){return(this.s<0)?this.negate():this}function U(Z){var ab=this.s-Z.s;
if(ab!==0){return ab}var aa=this.t;ab=aa-Z.t;if(ab!==0){return ab}while(--aa>=0){if((ab=this[aa]-Z[aa])!==0){return ab}}return 0}function T(Z){var ab=1,aa;
if((aa=Z>>>16)!==0){Z=aa;ab+=16}if((aa=Z>>8)!==0){Z=aa;ab+=8}if((aa=Z>>4)!==0){Z=aa;ab+=4}if((aa=Z>>2)!==0){Z=aa;ab+=2}if((aa=Z>>1)!==0){Z=aa;ab+=1}return ab}function g(){if(this.t<=0){return 0}return this.DB*(this.t-1)+T(this[this.t-1]^(this.s&this.DM))}function a(ab,aa){var Z;
for(Z=this.t-1;Z>=0;--Z){aa[Z+ab]=this[Z]}for(Z=ab-1;Z>=0;--Z){aa[Z]=0}aa.t=this.t+ab;aa.s=this.s}function y(ab,aa){for(var Z=ab;Z<this.t;++Z){aa[Z-ab]=this[Z]}aa.t=Math.max(this.t-ab,0);aa.s=this.s}function s(ag,ac){var aa=ag%this.DB;var Z=this.DB-aa;var ae=(1<<Z)-1;var ad=Math.floor(ag/this.DB),af=(this.s<<aa)&this.DM,ab;for(ab=this.t-1;ab>=0;--ab){ac[ab+ad+1]=(this[ab]>>Z)|af;af=(this[ab]&ae)<<aa}for(ab=ad-1;ab>=0;--ab){ac[ab]=0}ac[ad]=af;ac.t=this.t+ad+1;ac.s=this.s;ac.clamp()}function P(af,ac){ac.s=this.s;var ad=Math.floor(af/this.DB);if(ad>=this.t){ac.t=0;return}var aa=af%this.DB;var Z=this.DB-aa;
var ae=(1<<aa)-1;ac[0]=this[ad]>>aa;for(var ab=ad+1;ab<this.t;++ab){ac[ab-ad-1]|=(this[ab]&ae)<<Z;ac[ab-ad]=this[ab]>>aa}if(aa>0){ac[this.t-ad-1]|=(this.s&ae)<<Z}ac.t=this.t-ad;ac.clamp()}function h(aa,ac){var ab=0,ad=0,Z=Math.min(aa.t,this.t);while(ab<Z){ad+=this[ab]-aa[ab];ac[ab++]=ad&this.DM;ad>>=this.DB}if(aa.t<this.t){ad-=aa.s;while(ab<this.t){ad+=this[ab];ac[ab++]=ad&this.DM;ad>>=this.DB}ad+=this.s}else{ad+=this.s;while(ab<aa.t){ad-=aa[ab];ac[ab++]=ad&this.DM;ad>>=this.DB}ad-=aa.s}ac.s=(ad<0)?-1:0;if(ad<-1){ac[ab++]=this.DV+ad}else{if(ad>0){ac[ab++]=ad}}ac.t=ab;ac.clamp()}function N(aa,ac){var Z=this.abs(),ad=aa.abs();var ab=Z.t;ac.t=ab+ad.t;
while(--ab>=0){ac[ab]=0}for(ab=0;ab<ad.t;++ab){ac[ab+Z.t]=Z.am(0,ad[ab],ac,ab,0,Z.t)}ac.s=0;ac.clamp();if(this.s!=aa.s){d.ZERO.subTo(ac,ac)}}function z(ab){var aa,Z=this.abs();aa=ab.t=2*Z.t;while(--aa>=0){ab[aa]=0}for(aa=0;aa<Z.t-1;++aa){var ac=Z.am(aa,Z[aa],ab,2*aa,0,1);if((ab[aa+Z.t]+=Z.am(aa+1,2*Z[aa],ab,2*aa+1,ac,Z.t-aa-1))>=Z.DV){ab[aa+Z.t]-=Z.DV;ab[aa+Z.t+1]=1}}if(ab.t>0){ab[ab.t-1]+=Z.am(aa,Z[aa],ab,2*aa,0,1)}ab.s=0;ab.clamp()}function H(ai,af,ae){var ao=ai.abs();if(ao.t<=0){return}var ag=this.abs();if(ag.t<ao.t){if(null!==af&&undefined!==af){af.fromInt(0)}if(null!==ae&&undefined!==ae){this.copyTo(ae)}return}if(null===ae||undefined===ae){ae=l()}var ac=l(),Z=this.s,ah=ai.s;
var an=this.DB-T(ao[ao.t-1]);if(an>0){ao.lShiftTo(an,ac);ag.lShiftTo(an,ae)}else{ao.copyTo(ac);ag.copyTo(ae)}var ak=ac.t;var aa=ac[ak-1];if(aa===0){return}var aj=aa*(1<<this.F1)+((ak>1)?ac[ak-2]>>this.F2:0);var ar=this.FV/aj,aq=(1<<this.F1)/aj,ap=1<<this.F2;var am=ae.t,al=am-ak,ad=(null===af||undefined===af)?l():af;ac.dlShiftTo(al,ad);if(ae.compareTo(ad)>=0){ae[ae.t++]=1;ae.subTo(ad,ae)}d.ONE.dlShiftTo(ak,ad);ad.subTo(ac,ac);while(ac.t<ak){ac[ac.t++]=0}while(--al>=0){var ab=(ae[--am]==aa)?this.DM:Math.floor(ae[am]*ar+(ae[am-1]+ap)*aq);if((ae[am]+=ac.am(0,ab,ae,al,0,ak))<ab){ac.dlShiftTo(al,ad);ae.subTo(ad,ae);while(ae[am]<--ab){ae.subTo(ad,ae)}}}if(null!==af&&undefined!==af){ae.drShiftTo(ak,af);if(Z!=ah){d.ZERO.subTo(af,af)}}ae.t=ak;ae.clamp();if(an>0){ae.rShiftTo(an,ae)}if(Z<0){d.ZERO.subTo(ae,ae)}}function j(Z){var aa=l();
this.abs().divRemTo(Z,null,aa);if(this.s<0&&aa.compareTo(d.ZERO)>0){Z.subTo(aa,aa)}return aa}function V(Z){this.m=Z}function v(Z){if(Z.s<0||Z.compareTo(this.m)>=0){return Z.mod(this.m)}else{return Z}}function p(Z){return Z}function c(Z){Z.divRemTo(this.m,null,Z)}function W(Z,ab,aa){Z.multiplyTo(ab,aa);this.reduce(aa)}function X(Z,aa){Z.squareTo(aa);this.reduce(aa)}V.prototype.convert=v;V.prototype.revert=p;V.prototype.reduce=c;V.prototype.mulTo=W;V.prototype.sqrTo=X;function r(){if(this.t<1){return 0}var Z=this[0];if((Z&1)===0){return 0}var aa=Z&3;aa=(aa*(2-(Z&15)*aa))&15;aa=(aa*(2-(Z&255)*aa))&255;aa=(aa*(2-(((Z&65535)*aa)&65535)))&65535;aa=(aa*(2-Z*aa%this.DV))%this.DV;return(aa>0)?this.DV-aa:-aa}function A(Z){this.m=Z;this.mp=Z.invDigit();this.mpl=this.mp&32767;this.mph=this.mp>>15;this.um=(1<<(Z.DB-15))-1;this.mt2=2*Z.t}function q(Z){var aa=l();Z.abs().dlShiftTo(this.m.t,aa);aa.divRemTo(this.m,null,aa);if(Z.s<0&&aa.compareTo(d.ZERO)>0){this.m.subTo(aa,aa)}return aa}function R(Z){var aa=l();Z.copyTo(aa);this.reduce(aa);return aa}function E(Z){while(Z.t<=this.mt2){Z[Z.t++]=0}for(var ab=0;ab<this.m.t;++ab){var aa=Z[ab]&32767;
var ac=(aa*this.mpl+(((aa*this.mph+(Z[ab]>>15)*this.mpl)&this.um)<<15))&Z.DM;aa=ab+this.m.t;Z[aa]+=this.m.am(0,ac,Z,ab,0,this.m.t);while(Z[aa]>=Z.DV){Z[aa]-=Z.DV;Z[++aa]++}}Z.clamp();Z.drShiftTo(this.m.t,Z);if(Z.compareTo(this.m)>=0){Z.subTo(this.m,Z)}}function k(Z,aa){Z.squareTo(aa);this.reduce(aa)}function i(Z,ab,aa){Z.multiplyTo(ab,aa);this.reduce(aa)}A.prototype.convert=q;A.prototype.revert=R;A.prototype.reduce=E;A.prototype.mulTo=i;A.prototype.sqrTo=k;function u(){return 0===((this.t>0)?(this[0]&1):this.s)}function e(ae,af){if(ae>4294967295||ae<1){return d.ONE}var ad=l(),Z=l(),ac=af.convert(this),ab=T(ae)-1;ac.copyTo(ad);while(--ab>=0){af.sqrTo(ad,Z);if((ae&(1<<ab))>0){af.mulTo(Z,ac,ad)}else{var aa=ad;ad=Z;Z=aa}}return af.revert(ad)}function C(aa,Z){var ab;if(aa<256||Z.isEven()){ab=new V(Z)}else{ab=new A(Z)}return this.exp(aa,ab)}d.prototype.copyTo=n;d.prototype.fromInt=Q;d.prototype.fromString=L;d.prototype.clamp=O;d.prototype.dlShiftTo=a;d.prototype.drShiftTo=y;d.prototype.lShiftTo=s;d.prototype.rShiftTo=P;
d.prototype.subTo=h;d.prototype.multiplyTo=N;d.prototype.squareTo=z;d.prototype.divRemTo=H;d.prototype.invDigit=r;d.prototype.isEven=u;d.prototype.exp=e;d.prototype.toString=S;d.prototype.negate=M;d.prototype.abs=F;d.prototype.compareTo=U;d.prototype.bitLength=g;d.prototype.mod=j;d.prototype.modPowInt=C;d.ZERO=b(0);d.ONE=b(1);return d})();SYNO=window.SYNO||{};SYNO.Encryption=SYNO.Encryption||{};SYNO.Encryption.Base64=(function(){var d="0123456789abcdefghijklmnopqrstuvwxyz";function a(e){return d.charAt(e)}var c="ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz0123456789+/";var b="=";return{hex2b64:function(g){var f;var j;var e="";
for(f=0;f+3<=g.length;f+=3){j=parseInt(g.substring(f,f+3),16);e+=c.charAt(j>>6)+c.charAt(j&63)}if(f+1==g.length){j=parseInt(g.substring(f,f+1),16);e+=c.charAt(j<<2)}else{if(f+2==g.length){j=parseInt(g.substring(f,f+2),16);e+=c.charAt(j>>2)+c.charAt((j&3)<<4)}}while((e.length&3)>0){e+=b}return e},b64tohex:function(l){var h="";var j;var f=0;var g;for(j=0;j<l.length;++j){if(l.charAt(j)==b){break}var e=c.indexOf(l.charAt(j));if(e<0){continue}if(f===0){h+=a(e>>2);g=e&3;f=1}else{if(f==1){h+=a((g<<2)|(e>>4));g=e&15;f=2}else{if(f==2){h+=a(g);h+=a(e>>2);g=e&3;f=3}else{h+=a((g<<2)|(e>>4));h+=a(e&15);f=0}}}}if(f==1){h+=a(g<<2)}return h},b64toBA:function(j){var g=this.b64tohex(j);var f;var e=[];for(f=0;2*f<g.length;++f){e[f]=parseInt(g.substring(2*f,2*f+2),16)}return e}}})();

function login_sso(a){document.getElementById("login-button").disabled=true;
document.getElementById("login-status").innerHTML=_sso("common","msg_waiting");

SYNOSSOLOGIN.login(a.username.value,a.password.value,a.otpcode.value);return false}function login_render(){document.getElementById("login-button").innerHTML=_sso("common","dsm_login");document.getElementById("username").placeholder=_sso("login","user_account");
document.getElementById("password").placeholder=_sso("login","user_passwd");
document.getElementById("otpcode").placeholder=_sso("login","user_otp");
document.getElementById("username").focus()};

				