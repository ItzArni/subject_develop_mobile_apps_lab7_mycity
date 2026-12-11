package ru.kemsu.mobile.lab7.city

// Локальный справочник: интерфейс не зависит от сети.
data class Place(
    val id: Int,
    val title: String,
    val category: String,
    val address: String,
    val description: String,
    val photo: Int,
    val source: String
)

object CityData {
    val categories = listOf("Рестораны", "Парки", "Кофейни", "Кинотеатры", "Торговые центры")
    val places = listOf(
        Place(
            id = 0,
            title = "Port 42. Ресторан с видом на Томь.",
            category = "Рестораны",
            address = "Притомская набережная, 7",
            description = "Ресторан у реки Томь. Подойдет для обеда с видом на реку и прогулки по набережной после встречи.",
            photo = R.drawable.place_0,
            source = "https://visit-kemerovo.ru/poest"
        ),
        Place(
            id = 1,
            title = "Забой. Ресторан в шахтёрском стиле.",
            category = "Рестораны",
            address = "бульвар Строителей, 21",
            description = "Ресторан с шахтерским оформлением. Можно познакомиться с темой угольного Кузбасса через интерьер и кухню.",
            photo = R.drawable.place_1,
            source = "https://visit-kemerovo.ru/poest"
        ),
        Place(
            id = 2,
            title = "Мюнхен",
            category = "Рестораны",
            address = "Ленинградский проспект, 28/1",
            description = "Ресторан для встречи за общим столом. Выбран как вариант отдыха в компании.",
            photo = R.drawable.place_2,
            source = "https://visit-kemerovo.ru/poest"
        ),
        Place(
            id = 3,
            title = "Парк Ангелов",
            category = "Парки",
            address = "Кемерово",
            description = "Мемориальный парк на месте трагедии в «Зимней вишне». Подходит для спокойной прогулки и сохранения памяти.",
            photo = R.drawable.place_3,
            source = "https://visit-kemerovo.ru/hist"
        ),
        Place(
            id = 4,
            title = "Парк Антошка",
            category = "Парки",
            address = "Кемерово",
            description = "Семейный парк у реки Искитимки. Можно погулять вдоль воды и продолжить маршрут к парку Жукова.",
            photo = R.drawable.place_4,
            source = "https://visit-kemerovo.ru/hist"
        ),
        Place(
            id = 5,
            title = "Парк Чудес",
            category = "Парки",
            address = "Кемерово",
            description = "Старейший городской парк на берегу Томи. Место для прогулок и семейного отдыха.",
            photo = R.drawable.place_5,
            source = "https://visit-kemerovo.ru/hist"
        ),
        Place(
            id = 6,
            title = "Traveler's Coffee",
            category = "Кофейни",
            address = "50 лет Октября, 26",
            description = "Кофейня на улице 50 лет Октября. Подходит для встречи за кофе. На фотографии показан напиток сети.",
            photo = R.drawable.place_6,
            source = "https://firstmagazin.ru/kemerovo/kofejni"
        ),
        Place(
            id = 7,
            title = "Lemyr",
            category = "Кофейни",
            address = "Весенняя, 2",
            description = "Кофейня для встречи за кофе. Информация взята из справочника Афиша.",
            photo = R.drawable.place_7,
            source = "https://www.afisha.ru/kemerovo/restaurant/lemyr-39402/"
        ),
        Place(
            id = 8,
            title = "Surf Coffee x People",
            category = "Кофейни",
            address = "Демьяна Бедного, 6",
            description = "Кофейня для встречи за кофе. Информация взята из справочника Афиша.",
            photo = R.drawable.place_8,
            source = "https://www.surfcoffee.ru/people"
        ),
        Place(
            id = 9,
            title = "Космос",
            category = "Кинотеатры",
            address = "50 лет Октября, 28",
            description = "Кинотеатр: место для просмотра фильмов. Расписание уточняйте в источнике.",
            photo = R.drawable.place_9,
            source = "https://www.afisha.ru/kemerovo/cinema/kosmos-4114/"
        ),
        Place(
            id = 10,
            title = "Юбилейный",
            category = "Кинотеатры",
            address = "проспект Ленина, 91",
            description = "Кинотеатр с несколькими залами. Выбран для просмотра кино и встречи с друзьями. Фотография интерьера опубликована проектировщиком кинотеатра.",
            photo = R.drawable.place_10,
            source = "https://amtrus.ru/portfolio/kinoteatr-yubileynyy/"
        ),
        Place(
            id = 11,
            title = "Кузбасскино",
            category = "Кинотеатры",
            address = "Советский проспект, 4",
            description = "Культурная организация с кинопоказами. На фотографии показано историческое здание из раздела об истории Кузбасскино. Актуальную афишу смотрите в источнике.",
            photo = R.drawable.place_11,
            source = "https://kuzbasskino.ru/"
        ),
        Place(
            id = 12,
            title = "Лапландия",
            category = "Торговые центры",
            address = "Октябрьский проспект, 34",
            description = "Торговый центр для покупок и семейного досуга. На изображении представлен фирменный материал центра. Состав магазинов уточняйте на сайте.",
            photo = R.drawable.place_12,
            source = "https://laplandiya-mall.ru/"
        ),
        Place(
            id = 13,
            title = "Променад-1",
            category = "Торговые центры",
            address = "проспект Ленина, 90/1",
            description = "Торговый центр: магазины и возможности для отдыха. Состав арендаторов уточняйте на сайте.",
            photo = R.drawable.place_13,
            source = "https://kem.brekom.ru/centers/trade/8"
        ),
        Place(
            id = 14,
            title = "Летосити",
            category = "Торговые центры",
            address = "Московский проспект, 19",
            description = "Торговый центр с магазинами и местами для отдыха. На фотографии показана торговая зона с официального сайта.",
            photo = R.drawable.place_14,
            source = "https://letocity.ru/"
        )
    )
}
