<%@ page language="java" contentType="text/html; charset=ISO-8859-1"
    pageEncoding="ISO-8859-1"%>
<%@ page import="java.text.*" %>
<%@ page import="java.util.*" %>
<%@ page import="backend.DBservice.*" %>
<%@ page import="backend.classes.*" %>

<%
	IUtilService uDB = DBServiceFactory.getUtilService();
	
	%>
    
<script type="text/javascript">
	
		$(document).ready(function() {

			
			var date = new Date();
			
			
			var d = date.getDate();
			var m = date.getMonth();
			var y = date.getFullYear();
			
			
			
	
			var calendar = $('#calendar').fullCalendar({
				themeSystem: 'SpaceLab',	
				editable : false,
				/* header: {
					center : 'title',
					left : 'prev,next today',
					right: 'today prev,next '
			 }, */
			 header: {
					center : 'title',
					left : '',
					right: ''
			 },
				locale : 'it',
				slotLabelFormat: 'HH:mm',
				firstDay : 1,
				defaultView : 'agendaWeek',
				defaultDate : date.toISOString(),
				minTime : '13:00:00',
				maxTime : '19:00:00',
				displayEventTime : true,
				displayEventEnd: true,
				allDaySlot: false,
				allDayText: true,
				height: 'auto',
				eventColor: '#2a80b9',
				slotEventOverlap: false,
				slotDuration: '01:00:00',
				hiddenDays: [ 0 ],
				selectable: false,
				selectHelper: true,
				select: function(start, end) {
					$('#data-inizio').val($.fullCalendar.formatDate(start, "DD/MM/YYYY HH:mm"));
					$('#data-fine').val($.fullCalendar.formatDate(end, "DD/MM/YYYY HH:mm"));
					$('#add').modal('show');
					
				},events:[
					<%//scorrere l'elenco degli eventi = sportelli prenotati e per ognuno aggiungerlo al calendario nel modo seguente:
					Calendar dataMax = null;
					Calendar dataMin =null;
					int mese = 0;
					int anno = 0;
						dataMax = Calendar.getInstance();
						dataMin = Calendar.getInstance();
						if(request.getParameter("month") == null )
						{
						
						mese = dataMax.get(Calendar.MONTH);
						anno = dataMax.get(Calendar.YEAR);
						
						}
						else
						{
							String month;
							String[] date = request.getParameter("month").split("-");
							mese = Integer.parseInt(date[0]);
							anno = Integer.parseInt(date[1]);
						}
					
						
						dataMax.set(Calendar.MONTH, mese);
						dataMax.set(Calendar.YEAR, anno);
					    dataMax.set(Calendar.DAY_OF_MONTH, dataMax.getActualMaximum(Calendar.DAY_OF_MONTH));
					    dataMin.set(Calendar.MONTH, mese);
					    dataMin.set(Calendar.YEAR, anno);
					    dataMin.set(Calendar.DAY_OF_MONTH, dataMin.getActualMinimum(Calendar.DAY_OF_MONTH));
						
					
					ArrayList<SchoolDesk> elencoSportelli = uDB.getCorsiTraDate(dataMin.getTime(), dataMax.getTime());
					Student stud = (Student) session.getAttribute("nrBadge");
					//genero 
					for(SchoolDesk sd: elencoSportelli) {
						//nome dello sportello
						String titolo = sd.getProfessor().getName() + " " + sd.getProfessor().getSurname();
						
						//data inizio dello sportello
						Date dataI = sd.getStartdate().getTime();
						//data fine dello sportello
						Date dataF = sd.getEnddate().getTime();
						//le stesse date sotto forma di stringa
						SimpleDateFormat df = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
						String dataIS = df.format(dataI);
						String dataFS = df.format(dataF);%>
						{
							argomenti: '<%for(String arg: uDB.getArgomentiCorso(sd.getId())) {%><%=arg + " "%><%}%>',
							id: '<%=sd.getId()%>',
							title: '<%=sd.getTitolo().replace('_', ' ').replace(';', ' ')%>',
		           			start: '<%=dataIS%>',
		           			end: '<%=dataFS%>',
		           			<%if(stud != null) {
		           				if(sd.getStudents().contains(stud)) {%>
		           					//verde
		           					color: '#008000'
		           				<%} else {%>
		           					//blu
		           					color: '#2a80b9'
		           				<%}%>
		           			<%} else {%>
		           				//blu
		            			color: '#2a80b9'
		            		<%}%>
		            		
						},
					<%}%>
					
				],
				eventClick: function(event){
					
					$('.fc-button-prev span').click(function(){
						   alert('prev is clicked, do something');
						});

						$('.fc-button-next span').click(function(){
						   alert('nextis clicked, do something');
						});
				
					var session = '<%= request.getSession().getAttribute("nrBadge") %>';
					// la variabile è null e lo riconosce come stringa null
					if (session != "null" && session != '')
					{
						createIscrizione(event.id);
					}
					 else {
						 getArgomentiModale(event.id);
						/* var login = confirm('Perfavore, accedi allo sportello per iscriverti !');
						if(login) {
							window.location.href = "LoginStudent.jsp?link=calendarioCorsi.jsp";
						} */
						
					} 
						

				
				},
	
			    //eventRender: function(event, element) {
			    //    $(element).tooltip({title: event.title});             
			    //}
				eventMouseover: function(calEvent, jsEvent) {
					var tooltip = '<div class="tooltipevent tooltip" role="tooltip" position:absolute;z-index:10001;><div class="tooltip-arrow"></div><div class="tooltip-inner">' + calEvent.argomenti + '</div></div>';
				    //var tooltip = '<div class="tooltipevent tooltip" style="width:200px;height:100px;background:#ccc;position:absolute;z-index:10001;">' + calEvent.title + '</div>';
				    $("body").append(tooltip);
				    $('.tooltipevent').tooltip();
				    $(this).mouseover(function(e) {
				        $(this).css('z-index', 10000);
				        $('.tooltipevent').fadeIn('500');
				        $('.tooltipevent').fadeTo('10', 1.9);
				    }).mousemove(function(e) {
				        $('.tooltipevent').css('top', e.pageY + 10);
				        $('.tooltipevent').css('left', e.pageX + 20);
				    });
				},
	
				eventMouseout: function(calEvent, jsEvent) {
				     $(this).css('z-index', 8);
				     $('.tooltipevent').remove();
				}
	
	
			})
			
	
		});
		
	</script>
	
	<jsp:include page="crea-iscrizione-modal.jsp">
		<jsp:param value="calendarioCorsi.jsp" name="currentLoc"/>
	</jsp:include>
	
	<script>
	function mostraArgomenti(id) {
		//popolaModale(id);
		$('#argomentiCorso').modal('show');
	}
	function getArgomentiModale(corso) {
        //ajax implementation
		console.log('voglio creare modale, corso: '+corso);
        var xhttp = new XMLHttpRequest();
          xhttp.onreadystatechange = function() {
            if (this.readyState == 4 && this.status == 200) {
                 document.getElementById("argomentiCorso").innerHTML = this.responseText;
                 mostraArgomenti(corso);
            }
          };
          xhttp.open("GET", "ArgomentiCorso.jsp?idCorso="+corso, false);
          xhttp.send();
    }
	</script>