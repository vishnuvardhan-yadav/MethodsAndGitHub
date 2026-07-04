public class Student {

    int java, sql, html, css, javascript;
    int total;
    double percentage;

    public void readMarks() {
        java = 90;
        sql = 85;
        html = 80;
        css = 95;
        javascript = 90;
    }

    public void calculatePercentage() {
        total = java + sql + html + css + javascript;
        percentage = (total / 500.0) * 100;

        System.out.println("******** Student Report ********");
        System.out.println("Marks:");
        System.out.println("Java       : " + java);
        System.out.println("SQL        : " + sql);
        System.out.println("HTML       : " + html);
        System.out.println("CSS        : " + css);
        System.out.println("JavaScript : " + javascript);
        System.out.println("Total Marks: " + total);
        System.out.println("Percentage : " + percentage + "%");
    }

    public static void main(String[] args) {
        Student student = new Student();
        student.readMarks();
        student.calculatePercentage();
    }
}