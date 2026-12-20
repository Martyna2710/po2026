package symulator;

public interface SamochodListener {
    void update();
}
//interfejs wzorcra Obserwator (kontakt) - każda klasa, która chce dostawać powiadomienia
//o zmianach w samochodzie (np. GUI) \, musi mieć zaimplementowną metodę update();