## Mitä tarkoittaa navigointi Jetpack Composessa?

Jetpack Composessa voidaan mahdollistaa eri ruutujen välistä sujuvaa liikkumista käyttäen Navigation Compose navigointikirjastoa. Navigation Compose korvaa vanhan Fragment-pohjaisen Navigation Component kirjaston modernilla komponenttipohjaisella ratkaisulla.

Navigation Composen ominaisuuksia ovat esim. automaattinen bakc stack -hallinta, animaatiot ja integraatio ViewModelin kanssa.

### Mitä ovat NavHost ja NavController?

NavHost ja NavController ovat Navigation Composen keskeiset komponentit. NavHost näyttää nykyisen ruudun, toimii säiliönä jokaiselle ruudulle ja määrittelee navigaatiokaavion.

NavController hallitsee NavHostin navigointia. Käyttäen NavControllerin tarjoamia metodeja, sovelluksen kehittäjä voi määritellä navigaation.

### Miten tämän sovelluksen navigaatiorakenne on toteutettu?

Tässä sovelluksessa on erittäin yksinkertainen navigaatiorakenne. Sovelluksessa on vain kolme ruutua: kotiruutu, kalenteriruutu ja asetusruutu. Kotiruudusta voi siirtyä jompaankumpaan kalenteriruutuun tai asetusruutuun, mutta näistä kahdesta ruudusta voi mennä vain takaperin takaisin kotiruutuun.

### Miten MVVM ja navigointi yhdistyvät (yksi ViewModel kahdelle screenille)?

Navigointi helpottaa MVVM-arkkitehtuurin ylläpitoa, sillä käyttäen MainActivity.kt tiedostoa juurena, ohjelman eri toiminnot voi jakaa yksinkertaisemmin jokaiselle ruudulle ja toiminnolle. Juuritiedostosta voi jakaa komponentteihin tarvittavat tiedot helposti, joko antaen oikeudet juuritiedoston ViewModeliin, tai antamalla tietyn pätkän ViewModelista ruudulle.

### Miten ViewModelin tila jaetaan kummankin ruudun välillä?

Juuritiedostossa (MainActivity.kt) määritetään ViewModel, ja sieltä ruuduille voidaan jakaa viittaus alkuperäiseen ViewModeliin, tai vaan pätkään ViewModelia.

### Miten CalendarScreen on toteutettu (miten tehtävät ryhmitellään / esitetään kalenterimaisesti)?

Kalenteriruutu on tässä sovelluksessa toteutettu lähes mahdollisimman yksinkertaisesti. Tehtävät ryhmitetään ja lajitellaan päivämäärän mukaan ja esitetään listana päivämääriltään.

### Miten AlertDialog hoitaa addTask ja editTask?

Tässä sovelluksessa on vain yksi AlertDialog-funktio kummallekkin tehtävän lisäämiselle ja muokkaamiselle. TaskDialog-funktio ottaa parametrinä vaihtoehtoisen Task-olion ja onConfirm-funktion, mikä mahdollistaa kummankin lisäämisen ja editoinnin. Jos komponenttiin syötetään Task, tekstilaatikot täyttyvät Taskin tiedoilla. Jos Taskia ei syötetä, tekstilaatikot ovat aluksi tyhjiä. 

Jos lisäät Taskia, onConfirmiin annetaan callback-funktioksi ViewModelin addTask-funktio johon syötetään luodun Taskin tiedot. Jos muokkaat taskia, onConfirmiin annetaan callback-funktioksi ViewModelin updateTask-funktio, joka ottaa parametriksi muokatun Taskin ja muokkaa olemassa olevan Taskin sen mukaiseksi.
