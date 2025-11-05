# Lo Sportello Didattico

Applicazione web full-stack per la digitalizzazione e la gestione dello sportello didattico di un istituto scolastico. Questo progetto è stato sviluppato come parte di un'attività curriculare durante il liceo, rappresentando una delle mie prime incursioni complete nello sviluppo software.

## 🚀 Visione del Progetto

L'obiettivo era creare un sistema centralizzato per sostituire il processo manuale di prenotazione degli sportelli di recupero. L'applicazione è progettata per servire tre tipi di utenti: studenti, professori e amministratori, ognuno con le proprie funzionalità e permessi specifici.

### Funzionalità Principali
*   **Gestione Utenti:** Sistema di login per amministratori, professori e (implicitamente) studenti.
*   **Dashboard Amministratore:** Un pannello di controllo per la gestione di corsi, professori e studenti.
*   **CRUD Completo:** Funzionalità per creare, leggere, aggiornare ed eliminare sportelli e professori.
*   **Caricamento Dinamico:** Utilizzo di AJAX per aggiornare le liste di corsi e professori senza ricaricare l'intera pagina.
*   **Calendario Interattivo:** Integrazione della libreria FullCalendar per una visualizzazione intuitiva degli sportelli.
*   **Esportazione Dati:** Funzionalità per esportare le liste di professori in formato CSV.

## 🛠️ Stack Tecnologico e Architettura

Questo progetto è stato costruito utilizzando lo stack classico di **Java Enterprise Edition (Java EE)**, dimostrando una comprensione fondamentale dell'architettura web "Model 2" (un precursore del moderno MVC).

*   **Backend:**
    *   **Linguaggio:** Java
    *   **Architettura:** Java Servlets (Controller) e JSP (View)
    *   **Database:** MySQL
    *   **Connettività DB:** JDBC puro per la gestione manuale di connessioni, statement e result set.
    *   **Pattern di Design:**
        *   **DAO (Data Access Object):** per separare la logica di business dall'accesso ai dati.
        *   **Factory Pattern:** per l'istanziamento dei servizi del database.

*   **Frontend:**
    *   HTML, CSS, JavaScript
    *   **Librerie:** jQuery per la manipolazione del DOM e le chiamate AJAX, Bootstrap per il layout, FullCalendar per la visualizzazione a calendario.

## 💡 Riflessioni e Apprendimenti

Essendo un progetto sviluppato in giovane età, rappresenta una fotografia delle mie competenze in quel momento. Se dovessi ricostruirlo oggi, adotterei un approccio più moderno:

*   **Backend:** Utilizzerei un framework come **Spring Boot** per ridurre il boilerplate e gestire le dipendenze, e un **ORM** come **JPA/Hibernate** per un accesso ai dati più sicuro e astratto.
*   **Frontend:** Sostituirei l'approccio basato su JSP e jQuery con un framework single-page come **Angular** o React, creando una netta separazione tra backend (API REST) e frontend.

Tuttavia, questo progetto è stato fondamentale per il mio apprendimento, in quanto mi ha costretto a gestire manualmente aspetti come la connessione al database e il ciclo di vita delle richieste/risposte HTTP, fornendomi una solida comprensione delle basi dello sviluppo web.

