package backend.DBservice;

public class DBServiceFactory {
	
	public static IAdminService getAdminService() {
		return (IAdminService)new AdminServiceImpl();
	}
	
	public static IDocenteService getDocenteService() {
		return (IDocenteService)new DocenteServiceImpl();
	}
	
	public static IStudenteService getStudenteService() {
		return (IStudenteService)new StudenteServiceImpl();
	}
	
	public static IUtilService getUtilService() {
		return (IUtilService)new UtilServiceImpl();
	}

}
