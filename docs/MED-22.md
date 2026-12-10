1. MapStruct powstaje w czasie kompilacji projektu. Po wpisaniu go jako zależność `mapstruct` oraz procesor adnotacji
   `mapstruct-processor` w pliku .pom. Na
   podstawie adnotacji budowany jest kod który jest implementacją napisanego interfejsu mappera danej klasy. W naszym
   przypadku wygenerowaną implementację można zobaczyć w
   `target/generated-sources/annotations/com/github/tlewandster/medical_clinic/mapper/PatientMapperImpl.java`.
2. W .pom procesor adnotacji Lombok musi być przed MapStruct, bo generuje wykorzystywane przez niego gettery i settery.
   Przy złej kolejności mapper wypełni wszystko nullami.
3. Adnotacja `@Mapper(componentModel = "spring")` na klasie interfejsu powoduje potraktowanie implementacji jako beana.
4. Adnotacja `@Mapper(unmappedTargetPolicy = ReportingPolicy.ERROR)` na klasie interfejsu zatrzymuje kompilację w
   momencie gdy tworzone przez mapper klasa nie ma pokrycia pól względem klasy źródłowej co zapobiega cichemu tworzeniu
   pól z null. Nadmiarowe pola nie dają błędu.
5. Przy konwersji obiektu z command MapStruct tworzy takowy z buildera na podstawie pól z command. build() wywołuje
   konstruktor z regułami.
6. Adnotacja `@MappingTarget` na parametrze pozwala na update danego obiektu zamiast tworzenia nowego. Adnotacja
   `@Mapping(target = "id", ignore = true)` nad metodą dotyczącą updeatu obiektu zapobiega pilnowanemu przez
   `unmappedTargetPolicy` błedowi kompilatora `Unmapped target property: "id".` spowodowanego przez celowe nie
   przekazywanie w updacie pola `id`. Brak pola `password` nie daje błędu, bo to pole nie ma w klasie settera.
7. Lombok dla buildera `Patient` generuje wewnętrzną klasę `PatientBuilder` z oddzielną metodą dla każdego pola
   przekazanego do konstruktora z adnotacją @Builder, metodę
   build() do budowania instancji `Patient` i toString(). W klasie głównej generowana jest także metoda builder()
   tworząca instancję buildera. Gotową klasę można podejrzeć w Intellij, po kompilacji w
   `target/classes/com/github/tlewandster/medical_clinic/model/Patient.class`. W terminalu to samo daje javap -p.