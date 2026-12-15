import java.sql.*;
import java.util.*;

class DBConnection
{
    static Connection getConnection() throws SQLException
    {
        return DriverManager.getConnection(
            "jdbc:mysql://localhost:3306/",
            "root",
            "bharath66143"
        );
    }
}

class Employee
{
    private int id;
    private String name;
    private String designation;
    private String department;
    private double salary;

    Employee(String name, String designation, String department, double salary)
    {
        this.name = name;
        this.designation = designation;
        this.department = department;
        this.salary = salary;
    }

    Employee(int id, String name, String designation, String department, double salary)
    {
        this.id = id;
        this.name = name;
        this.designation = designation;
        this.department = department;
        this.salary = salary;
    }

    public int getId()
    {
        return id;
    }

    public String getName()
    {
        return name;
    }

    public String getDesignation()
    {
        return designation;
    }

    public String getDepartment()
    {
        return department;
    }

    public double getSalary()
    {
        return salary;
    }

    public void display()
    {
        System.out.println(id + " " + name + " " + designation + " " + department + " " + salary);
    }
}

class EmployeeDAO
{
    public void insert(Employee e) throws SQLException
    {
        String query = "INSERT INTO company_db.employees (employee_name, designation, department, salary) VALUES (?, ?, ?, ?)";

        try(Connection con = DBConnection.getConnection();
            PreparedStatement ps = con.prepareStatement(query))
        {
            ps.setString(1, e.getName());
            ps.setString(2, e.getDesignation());
            ps.setString(3, e.getDepartment());
            ps.setDouble(4, e.getSalary());

            ps.executeUpdate();
            System.out.println("Employee Inserted Successfully");
        }
    }

    public ArrayList<Employee> display() throws SQLException
    {
        ArrayList<Employee> list = new ArrayList<>();

        String query = "SELECT * FROM company_db.employees";

        try(Connection con = DBConnection.getConnection();
            Statement st = con.createStatement();
            ResultSet rs = st.executeQuery(query))
        {
            while(rs.next())
            {
                list.add(new Employee(
                    rs.getInt("employee_id"),
                    rs.getString("employee_name"),
                    rs.getString("designation"),
                    rs.getString("department"),
                    rs.getDouble("salary")
                ));
            }
        }

        return list;
    }

    public Employee search(int id) throws SQLException
    {
        String query = "SELECT * FROM company_db.employees WHERE employee_id = ?";

        try(Connection con = DBConnection.getConnection();
            PreparedStatement ps = con.prepareStatement(query))
        {
            ps.setInt(1, id);

            try(ResultSet rs = ps.executeQuery())
            {
                if(rs.next())
                {
                    return new Employee(
                        rs.getInt("employee_id"),
                        rs.getString("employee_name"),
                        rs.getString("designation"),
                        rs.getString("department"),
                        rs.getDouble("salary")
                    );
                }
            }
        }

        return null;
    }

    public boolean update(int id, double salary) throws SQLException
    {
        String query = "UPDATE company_db.employees SET salary = ? WHERE employee_id = ?";

        try(Connection con = DBConnection.getConnection();
            PreparedStatement ps = con.prepareStatement(query))
        {
            ps.setDouble(1, salary);
            ps.setInt(2, id);

            return ps.executeUpdate() > 0;
        }
    }

    public boolean delete(int id) throws SQLException
    {
        String query = "DELETE FROM company_db.employees WHERE employee_id = ?";

        try(Connection con = DBConnection.getConnection();
            PreparedStatement ps = con.prepareStatement(query))
        {
            ps.setInt(1, id);
            return ps.executeUpdate() > 0;
        }
    }
}

class EmployeeService
{
    EmployeeDAO dao = new EmployeeDAO();

    void insert(Employee e) throws SQLException
    {
        dao.insert(e);
    }

    void display() throws SQLException
    {
        for(Employee e : dao.display())
        {
            e.display();
        }
    }

    void search(int id) throws SQLException
    {
        Employee e = dao.search(id);

        if(e != null)
            e.display();
        else
            System.out.println("Employee Not Found");
    }

    void update(int id, double salary) throws SQLException
    {
        if(dao.update(id, salary))
            System.out.println("Salary Updated");
        else
            System.out.println("Employee Not Found");
    }

    void delete(int id) throws SQLException
    {
        if(dao.delete(id))
            System.out.println("Employee Deleted");
        else
            System.out.println("Employee Not Found");
    }
}

class Student
{
    private int id;
    private String name;
    private String email;
    private String department;
    private double marks;

    Student(String name, String email, String department, double marks)
    {
        this.name = name;
        this.email = email;
        this.department = department;
        this.marks = marks;
    }

    Student(int id, String name, String email, String department, double marks)
    {
        this.id = id;
        this.name = name;
        this.email = email;
        this.department = department;
        this.marks = marks;
    }

    public int getId()
    {
        return id;
    }

    public String getName()
    {
        return name;
    }

    public String getEmail()
    {
        return email;
    }

    public String getDepartment()
    {
        return department;
    }

    public double getMarks()
    {
        return marks;
    }

    public void display()
    {
        System.out.println(id + " " + name + " " + email + " " + department + " " + marks);
    }
}

class StudentDAO
{
    public ArrayList<Student> getStudents() throws SQLException
    {
        ArrayList<Student> list = new ArrayList<>();

        String query = "SELECT * FROM student_db.students";

        try(Connection con = DBConnection.getConnection();
            Statement st = con.createStatement();
            ResultSet rs = st.executeQuery(query))
        {
            while(rs.next())
            {
                list.add(new Student(
                    rs.getInt("student_id"),
                    rs.getString("student_name"),
                    rs.getString("email"),
                    rs.getString("department"),
                    rs.getDouble("marks")
                ));
            }
        }

        return list;
    }

    public void insert(Student s) throws SQLException
    {
        String query = "INSERT INTO student_db.students (student_name, email, department, marks) VALUES (?, ?, ?, ?)";

        try(Connection con = DBConnection.getConnection();
            PreparedStatement ps = con.prepareStatement(query))
        {
            ps.setString(1, s.getName());
            ps.setString(2, s.getEmail());
            ps.setString(3, s.getDepartment());
            ps.setDouble(4, s.getMarks());

            ps.executeUpdate();
            System.out.println("Student Inserted Successfully");
        }
    }
}

class StudentService
{
    StudentDAO dao = new StudentDAO();

    ArrayList<Student> students = new ArrayList<>();

    void refresh() throws SQLException
    {
        students = dao.getStudents();
    }

    void display() throws SQLException
    {
        refresh();

        for(Student s : students)
        {
            s.display();
        }
    }

    void searchDepartment(String department) throws SQLException
    {
        refresh();

        boolean found = false;

        for(Student s : students)
        {
            if(s.getDepartment().equalsIgnoreCase(department))
            {
                s.display();
                found = true;
            }
        }

        if(!found)
            System.out.println("No Students Found");
    }

    void highestMarks() throws SQLException
    {
        refresh();

        if(students.isEmpty())
        {
            System.out.println("No Students Available");
            return;
        }

        Student highest = students.get(0);

        for(Student s : students)
        {
            if(s.getMarks() > highest.getMarks())
                highest = s;
        }

        highest.display();
    }

    void insert(Student s) throws SQLException
    {
        dao.insert(s);
        refresh();
        System.out.println("ArrayList Refreshed");
    }
}

class Product
{
    private int id;
    private String name;
    private String category;
    private double price;
    private int quantity;

    Product(int id, String name, String category, double price, int quantity)
    {
        this.id = id;
        this.name = name;
        this.category = category;
        this.price = price;
        this.quantity = quantity;
    }

    public int getId()
    {
        return id;
    }

    public String getName()
    {
        return name;
    }

    public String getCategory()
    {
        return category;
    }

    public double getPrice()
    {
        return price;
    }

    public int getQuantity()
    {
        return quantity;
    }

    public void display()
    {
        System.out.println(id + " " + name + " " + category + " " + price + " " + quantity);
    }
}

class ProductDAO
{
    public HashMap<Integer, Product> getProducts() throws SQLException
    {
        HashMap<Integer, Product> map = new HashMap<>();

        String query = "SELECT * FROM inventory_db.products";

        try(Connection con = DBConnection.getConnection();
            Statement st = con.createStatement();
            ResultSet rs = st.executeQuery(query))
        {
            while(rs.next())
            {
                Product p = new Product(
                    rs.getInt("product_id"),
                    rs.getString("product_name"),
                    rs.getString("category"),
                    rs.getDouble("price"),
                    rs.getInt("quantity")
                );

                map.put(p.getId(), p);
            }
        }

        return map;
    }

    public boolean update(int id, int quantity) throws SQLException
    {
        String query = "UPDATE inventory_db.products SET quantity = ? WHERE product_id = ?";

        try(Connection con = DBConnection.getConnection();
            PreparedStatement ps = con.prepareStatement(query))
        {
            ps.setInt(1, quantity);
            ps.setInt(2, id);

            return ps.executeUpdate() > 0;
        }
    }
}

class ProductService
{
    ProductDAO dao = new ProductDAO();

    HashMap<Integer, Product> products = new HashMap<>();

    void refresh() throws SQLException
    {
        products = dao.getProducts();
    }

    void display() throws SQLException
    {
        refresh();

        for(Product p : products.values())
        {
            p.display();
        }
    }

    void search(int id) throws SQLException
    {
        refresh();

        Product p = products.get(id);

        if(p != null)
            p.display();
        else
            System.out.println("Product Not Found");
    }

    void lowStock() throws SQLException
    {
        refresh();

        for(Product p : products.values())
        {
            if(p.getQuantity() < 10)
                p.display();
        }
    }

    void update(int id, int quantity) throws SQLException
    {
        if(quantity < 0)
        {
            System.out.println("Invalid Quantity");
            return;
        }

        if(dao.update(id, quantity))
        {
            refresh();
            System.out.println("Product Updated and HashMap Synchronized");
        }
        else
        {
            System.out.println("Product Not Found");
        }
    }
}

class Book
{
    private int id;
    private String name;
    private String author;
    private double price;
    private int copies;

    Book(String name, String author, double price, int copies)
    {
        this.name = name;
        this.author = author;
        this.price = price;
        this.copies = copies;
    }

    Book(int id, String name, String author, double price, int copies)
    {
        this.id = id;
        this.name = name;
        this.author = author;
        this.price = price;
        this.copies = copies;
    }

    public int getId()
    {
        return id;
    }

    public String getName()
    {
        return name;
    }

    public String getAuthor()
    {
        return author;
    }

    public double getPrice()
    {
        return price;
    }

    public int getCopies()
    {
        return copies;
    }

    public void display()
    {
        System.out.println(id + " " + name + " " + author + " " + price + " " + copies);
    }
}

class BookDAO
{
    public ArrayList<Book> getBooks() throws SQLException
    {
        ArrayList<Book> list = new ArrayList<>();

        String query = "SELECT * FROM library_db.books";

        try(Connection con = DBConnection.getConnection();
            Statement st = con.createStatement();
            ResultSet rs = st.executeQuery(query))
        {
            while(rs.next())
            {
                list.add(new Book(
                    rs.getInt("book_id"),
                    rs.getString("book_name"),
                    rs.getString("author"),
                    rs.getDouble("price"),
                    rs.getInt("available_copies")
                ));
            }
        }

        return list;
    }

    public void insert(Book b) throws SQLException
    {
        String query = "INSERT INTO library_db.books (book_name, author, price, available_copies) VALUES (?, ?, ?, ?)";

        try(Connection con = DBConnection.getConnection();
            PreparedStatement ps = con.prepareStatement(query))
        {
            ps.setString(1, b.getName());
            ps.setString(2, b.getAuthor());
            ps.setDouble(3, b.getPrice());
            ps.setInt(4, b.getCopies());

            ps.executeUpdate();
        }
    }

    public boolean update(int id, int copies) throws SQLException
    {
        String query = "UPDATE library_db.books SET available_copies = ? WHERE book_id = ?";

        try(Connection con = DBConnection.getConnection();
            PreparedStatement ps = con.prepareStatement(query))
        {
            ps.setInt(1, copies);
            ps.setInt(2, id);

            return ps.executeUpdate() > 0;
        }
    }

    public boolean delete(int id) throws SQLException
    {
        String query = "DELETE FROM library_db.books WHERE book_id = ?";

        try(Connection con = DBConnection.getConnection();
            PreparedStatement ps = con.prepareStatement(query))
        {
            ps.setInt(1, id);

            return ps.executeUpdate() > 0;
        }
    }
}

class LibraryService
{
    BookDAO dao = new BookDAO();

    ArrayList<Book> books = new ArrayList<>();
    HashSet<String> authors = new HashSet<>();
    HashMap<Integer, Book> bookMap = new HashMap<>();

    void refresh() throws SQLException
    {
        books = dao.getBooks();

        authors.clear();
        bookMap.clear();

        for(Book b : books)
        {
            authors.add(b.getAuthor());
            bookMap.put(b.getId(), b);
        }
    }

    void display() throws SQLException
    {
        refresh();

        for(Book b : books)
            b.display();
    }

    void displayAuthors() throws SQLException
    {
        refresh();

        for(String author : authors)
            System.out.println(author);
    }

    void search(int id) throws SQLException
    {
        refresh();

        Book b = bookMap.get(id);

        if(b != null)
            b.display();
        else
            System.out.println("Book Not Found");
    }

    void searchAuthor(String author) throws SQLException
    {
        refresh();

        boolean found = false;

        for(Book b : books)
        {
            if(b.getAuthor().equalsIgnoreCase(author))
            {
                b.display();
                found = true;
            }
        }

        if(!found)
            System.out.println("No Books Found");
    }

    void insert(Book b) throws SQLException
    {
        dao.insert(b);
        refresh();
        System.out.println("Book Inserted and Collections Updated");
    }

    void update(int id, int copies) throws SQLException
    {
        if(copies < 0)
        {
            System.out.println("Invalid Copies");
            return;
        }

        if(dao.update(id, copies))
        {
            refresh();
            System.out.println("Book Updated and Collections Synchronized");
        }
        else
        {
            System.out.println("Book Not Found");
        }
    }

    void delete(int id) throws SQLException
    {
        if(dao.delete(id))
        {
            refresh();
            System.out.println("Book Deleted and Collections Synchronized");
        }
        else
        {
            System.out.println("Book Not Found");
        }
    }
}

public class Main
{
    static Scanner sc = new Scanner(System.in);

    static EmployeeService es = new EmployeeService();
    static StudentService ss = new StudentService();
    static ProductService ps = new ProductService();
    static LibraryService ls = new LibraryService();

    public static void main(String[] args)
    {
        while(true)
        {
            try
            {
                System.out.println("\n===== JDBC OOPS AND COLLECTIONS =====");
                System.out.println("1. Employee Management");
                System.out.println("2. Student Management");
                System.out.println("3. Product Management");
                System.out.println("4. Library Management");
                System.out.println("5. Exit");

                System.out.print("Enter Choice: ");
                int choice = sc.nextInt();
                sc.nextLine();

                switch(choice)
                {
                    case 1:
                        employeeMenu();
                        break;

                    case 2:
                        studentMenu();
                        break;

                    case 3:
                        productMenu();
                        break;

                    case 4:
                        libraryMenu();
                        break;

                    case 5:
                        System.out.println("Application Closed");
                        sc.close();
                        return;

                    default:
                        System.out.println("Invalid Choice");
                }
            }
            catch(Exception e)
            {
                System.out.println("Error: " + e.getMessage());
            }
        }
    }

    static void employeeMenu() throws SQLException
    {
        while(true)
        {
            System.out.println("\n1.Insert 2.Display 3.Search 4.Update Salary 5.Delete 6.Back");
            System.out.print("Enter Choice: ");
            int ch = sc.nextInt();
            sc.nextLine();

            switch(ch)
            {
                case 1:
                    System.out.print("Name: ");
                    String name = sc.nextLine();

                    System.out.print("Designation: ");
                    String designation = sc.nextLine();

                    System.out.print("Department: ");
                    String department = sc.nextLine();

                    System.out.print("Salary: ");
                    double salary = sc.nextDouble();

                    es.insert(new Employee(name, designation, department, salary));
                    break;

                case 2:
                    es.display();
                    break;

                case 3:
                    System.out.print("Employee ID: ");
                    es.search(sc.nextInt());
                    break;

                case 4:
                    System.out.print("Employee ID: ");
                    int id = sc.nextInt();

                    System.out.print("New Salary: ");
                    salary = sc.nextDouble();

                    es.update(id, salary);
                    break;

                case 5:
                    System.out.print("Employee ID: ");
                    es.delete(sc.nextInt());
                    break;

                case 6:
                    return;

                default:
                    System.out.println("Invalid Choice");
            }
        }
    }

    static void studentMenu() throws SQLException
    {
        while(true)
        {
            System.out.println("\n1.Display 2.Search Department 3.Highest Marks 4.Insert 5.Back");
            System.out.print("Enter Choice: ");
            int ch = sc.nextInt();
            sc.nextLine();

            switch(ch)
            {
                case 1:
                    ss.display();
                    break;

                case 2:
                    System.out.print("Department: ");
                    ss.searchDepartment(sc.nextLine());
                    break;

                case 3:
                    ss.highestMarks();
                    break;

                case 4:
                    System.out.print("Name: ");
                    String name = sc.nextLine();

                    System.out.print("Email: ");
                    String email = sc.nextLine();

                    System.out.print("Department: ");
                    String department = sc.nextLine();

                    System.out.print("Marks: ");
                    double marks = sc.nextDouble();

                    ss.insert(new Student(name, email, department, marks));
                    break;

                case 5:
                    return;

                default:
                    System.out.println("Invalid Choice");
            }
        }
    }

    static void productMenu() throws SQLException
    {
        while(true)
        {
            System.out.println("\n1.Display 2.Search 3.Low Stock 4.Update Quantity 5.Back");
            System.out.print("Enter Choice: ");
            int ch = sc.nextInt();

            switch(ch)
            {
                case 1:
                    ps.display();
                    break;

                case 2:
                    System.out.print("Product ID: ");
                    ps.search(sc.nextInt());
                    break;

                case 3:
                    ps.lowStock();
                    break;

                case 4:
                    System.out.print("Product ID: ");
                    int id = sc.nextInt();

                    System.out.print("New Quantity: ");
                    int quantity = sc.nextInt();

                    ps.update(id, quantity);
                    break;

                case 5:
                    return;

                default:
                    System.out.println("Invalid Choice");
            }
        }
    }

    static void libraryMenu() throws SQLException
    {
        while(true)
        {
            System.out.println("\n1.Display Books 2.Unique Authors 3.Search ID");
            System.out.println("4.Search Author 5.Insert Book 6.Update Availability");
            System.out.println("7.Delete Book 8.Back");

            System.out.print("Enter Choice: ");
            int ch = sc.nextInt();
            sc.nextLine();

            switch(ch)
            {
                case 1:
                    ls.display();
                    break;

                case 2:
                    ls.displayAuthors();
                    break;

                case 3:
                    System.out.print("Book ID: ");
                    ls.search(sc.nextInt());
                    break;

                case 4:
                    System.out.print("Author: ");
                    ls.searchAuthor(sc.nextLine());
                    break;

                case 5:
                    System.out.print("Book Name: ");
                    String name = sc.nextLine();

                    System.out.print("Author: ");
                    String author = sc.nextLine();

                    System.out.print("Price: ");
                    double price = sc.nextDouble();

                    System.out.print("Available Copies: ");
                    int copies = sc.nextInt();

                    ls.insert(new Book(name, author, price, copies));
                    break;

                case 6:
                    System.out.print("Book ID: ");
                    int id = sc.nextInt();

                    System.out.print("Available Copies: ");
                    copies = sc.nextInt();

                    ls.update(id, copies);
                    break;

                case 7:
                    System.out.print("Book ID: ");
                    ls.delete(sc.nextInt());
                    break;

                case 8:
                    return;

                default:
                    System.out.println("Invalid Choice");
            }
        }
    }
}