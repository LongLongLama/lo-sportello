package backend.service;

public class FileServiceFactory {
	
	public static IFileService getFileService() {
		return (IFileService)new CSVFileService();
	}

}
