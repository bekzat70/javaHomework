public class Main {
    public static void main(String[] args) {
        MyClass bekzat = new MyClass("Бекзат", "Майрамбеков", 20, "Плов");
        String[] peaksoftCourses = {"Java", "20", "intelijj idea"};
        MyClass aibek = new MyClass("Айбек", "Турсунов", 22, peaksoftCourses, "Манты");
        System.out.println("Имя: " + bekzat.name);
        System.out.println("Фамилия: " + bekzat.surname);
        System.out.println("Возраст: " + bekzat.age);
        System.out.println("Любимая еда: " + bekzat.favoriteFood);
        System.out.println("");
        System.out.println("");
        System.out.println("");




        System.out.println("Имя: " + aibek.name);
        System.out.println("Фамилия: " + aibek.surname);
        System.out.println("Возраст: " + aibek.age);
        System.out.print("Курсы Peaksoft: ");
        if (aibek.courses != peaksoftCourses) {
            for (String course : aibek.courses) {
                System.out.print(course+" ");
            }
        }
        System.out.println("Любимая еда: " + aibek.favoriteFood);

    }
}
