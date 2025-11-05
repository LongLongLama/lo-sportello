package backend.DBservice;

import backend.classes.SchoolDesk;

public interface IDocenteService {
	void aggiungiSportello(SchoolDesk sportello);

	void modificaSportello(SchoolDesk sportello);

}
