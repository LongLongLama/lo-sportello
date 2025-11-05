package backend.service;

import java.io.BufferedReader;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.OutputStreamWriter;
import java.util.ArrayList;
import backend.beam.BeamParent;
import backend.utils.Utils;

public class CSVFileService implements IFileService {

	

	@Override
	public ByteArrayOutputStream esporta(ArrayList<? extends BeamParent> contenuto) {
		ByteArrayOutputStream res = new ByteArrayOutputStream();
		OutputStreamWriter writer = new OutputStreamWriter(res);
		
		try {
			writer.write("sep=" + Utils.CSV_SEPARATOR);
			writer.write("\r\n");
			writer.write(contenuto.get(0).csvHeader());
			writer.write("\r\n");
			for(BeamParent bp: contenuto) {
				writer.write(bp.toCSVString());
				writer.write("\r\n");
			}
			writer.flush();
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
		
		
		return res;
	}

	@Override
	public ArrayList<? extends BeamParent> importa(InputStream dataFromServlet, Class<? extends BeamParent> classe) throws Exception {
		ArrayList<BeamParent> ris = new ArrayList<BeamParent>();
		
		BufferedReader reader = new BufferedReader(new InputStreamReader(dataFromServlet));
		
		try {
			//salta la prima riga che contiene informazione sul separatore
			String first = reader.readLine();
			if(first.equals("sep=" + Utils.CSV_SEPARATOR)) {
				//salta la riga che contiene l'header
				reader.readLine();
			}
			
			String line = "";
			while((line = reader.readLine()) != null) {
				try {
					ris.add(classe.newInstance().init(line));
				} catch (InstantiationException | IllegalAccessException e) {
					// TODO Auto-generated catch block
					e.printStackTrace();
				}
			}
		} catch (Exception e1) {
			throw e1;
		}
		finally {
			try {
				dataFromServlet.close();
			} catch (IOException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
		}
		
		
		
		return ris;
	}
	
	

}