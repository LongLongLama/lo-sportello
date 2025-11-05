package backend.service;

import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayList;

import backend.beam.BeamParent;


public interface IFileService {
	
	public ByteArrayOutputStream esporta(ArrayList<? extends BeamParent> contenuto);
	
	/**
	 * 
	 * @param sorg:file csv da leggere
	 * @param classe: classe degli oggetti che si vogliono recuperare da csv es: Sportello.class
	 * @return
	 * @throws Exception 
	 * @throws IOException
	 */
	public ArrayList<? extends BeamParent> importa(InputStream dataFromServlet, Class<? extends BeamParent> classe) throws Exception;

}
