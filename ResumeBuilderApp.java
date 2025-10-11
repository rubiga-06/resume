import java.io.*;
import java.util.*;

class Resume {
    String fullName;
    String email;
    String phone;
    List<String> education = new ArrayList<>();
    List<String> experience = new ArrayList<>();
    List<String> skills = new ArrayList<>();
    List<String> projects = new ArrayList<>();
    List<String> certifications = new ArrayList<>();
    List<String> achievements = new ArrayList<>();
    List<String> extracurriculars = new ArrayList<>();
    String linkedin;
    String github;
    String codingPlatformName;
    String codingPlatformLink;
}

class User {
    String username;
    String password;
    Resume resume;
    public User(String username, String password) {
        this.username = username;
        this.password = password;
        this.resume = new Resume();
    }
}

public class ResumeBuilderApp {
    static Scanner sc = new Scanner(System.in);
    static Map<String, User> userData = new HashMap<>();
    static final String DATA_FOLDER = "users_txt";

    public static void main(String[] args) {
        while (true) {
            System.out.println("\n==== Resume Builder App ====");
            System.out.println("1. Sign Up");
            System.out.println("2. Login");
            System.out.println("3. Exit");
            System.out.print("Choose an option: ");
            int choice ;
            choice = sc.nextInt();
            sc.nextLine();
            if(choice <1 || choice >3) {
                System.out.println("Invalid input! Please enter a number.");
                sc.nextLine();
                continue;
            }
            switch (choice) {
                case 1 -> signUp();
                case 2 -> login();
                case 3 -> {
                    System.out.println("Exiting...");
                    System.exit(0);
                }
                default -> System.out.println("Invalid option!");
            }
        }
    }

    static void signUp() {
        System.out.print("Enter username: ");
        String username = sc.nextLine();
        System.out.print("Enter password: ");
        String password = sc.nextLine();

        if (userData.containsKey(username)) {
            System.out.println("Username already exists!");
            return;
        }

        User newUser = new User(username, password);
        userData.put(username, newUser);
        System.out.println("Sign Up successful!");
    }

    static void login() {
        System.out.print("Enter username: ");
        String username = sc.nextLine();
        System.out.print("Enter password: ");
        String password = sc.nextLine();

        if (userData.containsKey(username) && userData.get(username).password.equals(password)) {
            System.out.println("Login successful! Welcome " + username);
            fillResume(userData.get(username));

        } else {
            System.out.println("Login failed!");
        }
    }

    static boolean isValidEmail(String email) {
        
        return email.matches("^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+$");
    }

    static boolean isValidPhone(String phone) {
        
        return phone.matches("^[6-9]\\d{9}$");
    }

    static void fillResume(User user) {
        Resume resume = user.resume;

        System.out.println("\n--- Fill Resume Details ---");

        System.out.print("Full Name: ");
        resume.fullName = sc.nextLine();       
        while (true) {
            System.out.print("Email: ");
            String email = sc.nextLine();
            if (isValidEmail(email)) {
                resume.email = email;
                break;
            } else {
                System.out.println("Invalid email format. Please try again.");
            }
        }

        while (true) {
            System.out.print("Phone (10 digits): ");
            String phone = sc.nextLine();
            if (isValidPhone(phone)) {
                resume.phone = phone;
                break;
            } else {
                System.out.println("Invalid phone number. Enter a valid 10-digit number starting with 6–9.");
            }
        }
        
        System.out.println("Enter Education details (type 'done' to finish): ");
        while (true) {
            String edu = sc.nextLine();
            if (edu.equalsIgnoreCase("done")) break;
            resume.education.add(edu);
        }

        System.out.println("Enter Experience details (type 'done' to finish): ");
        while (true) {
            String exp = sc.nextLine();
            if (exp.equalsIgnoreCase("done")) break;
            resume.experience.add(exp);
        }

        System.out.println("Enter Skills (type 'done' to finish): ");
        while (true) {
            String skill = sc.nextLine();
            if (skill.equalsIgnoreCase("done")) break;
            resume.skills.add(skill);
        }

        System.out.println("Enter Projects (type 'done' to finish): ");
        while (true) {
            String project = sc.nextLine();
            if (project.equalsIgnoreCase("done")) break;
            resume.projects.add(project);
        }

        System.out.println("Enter Certifications (type 'done' to finish): ");
        while (true) {
            String cert = sc.nextLine();
            if (cert.equalsIgnoreCase("done")) break;
            resume.certifications.add(cert);
        }

        System.out.println("Enter Achievements (type 'done' to finish): ");
        while (true) {
            String ach = sc.nextLine();
            if (ach.equalsIgnoreCase("done")) break;
            resume.achievements.add(ach);
        }

        System.out.println("Enter Extracurricular Activities (type 'done' to finish): ");
        while (true) {
            String extra = sc.nextLine();
            if (extra.equalsIgnoreCase("done")) break;
            resume.extracurriculars.add(extra);
        }

        System.out.print("Enter LinkedIn profile link: ");
        resume.linkedin = sc.nextLine();
        System.out.print("Enter GitHub profile link: ");
        resume.github = sc.nextLine();
        System.out.print("Enter coding platform name (e.g., LeetCode, Codeforces): ");
        resume.codingPlatformName = sc.nextLine();
        System.out.print("Enter " + resume.codingPlatformName + " profile link: ");
        resume.codingPlatformLink = sc.nextLine();

        saveResumeToTxt(user);
        System.out.println("\nResume completed and saved successfully!");
        int c;
        System.out.println("Do you want to get job suggestions based on your skills ? (1 for Yes / 0 for No):");
        c = sc.nextInt();
        if(c==1)  JobSuggester.suggestJobs(user);
        else System.out.println("Thank you for using the Resume Builder App!");
    }

    static void saveResumeToTxt(User user) {
        try {
            File folder = new File(DATA_FOLDER);
            if (!folder.exists()) folder.mkdir();
            
            try (BufferedWriter bw = new BufferedWriter(new FileWriter(DATA_FOLDER + "/" + user.username + ".txt"))) {
                Resume r = user.resume;
                bw.write("===== Resume =====\n");
                bw.write("Name: " + r.fullName + "\n");
                bw.write("Email: " + r.email + "\n");
                bw.write("Phone: " + r.phone + "\n\n");

                bw.write("Education:\n");
                for (String edu : r.education) bw.write(". " + edu + "\n");

                bw.write("\nExperience:\n");
                for (String exp : r.experience) bw.write(". " + exp + "\n");

                bw.write("\nSkills:\n");
                for (String s : r.skills) bw.write(". " + s + "\n");

                bw.write("\nProjects:\n");
                for (String p : r.projects) bw.write(". " + p + "\n");

                bw.write("\nCertifications:\n");
                for (String c : r.certifications) bw.write(". " + c + "\n");

                bw.write("\nAchievements:\n");
                for (String a : r.achievements) bw.write(". " + a + "\n");

                bw.write("\nExtracurriculars:\n");
                for (String e : r.extracurriculars) bw.write(". " + e + "\n");

                if (r.linkedin != null && !r.linkedin.isEmpty()) bw.write("\nLinkedIn: " + r.linkedin + "\n");
                if (r.github != null && !r.github.isEmpty()) bw.write("GitHub: " + r.github + "\n");
                if (r.codingPlatformName != null && r.codingPlatformLink != null &&
                        !r.codingPlatformName.isEmpty() && !r.codingPlatformLink.isEmpty())
                    bw.write(r.codingPlatformName + ": " + r.codingPlatformLink + "\n");
            }
        } catch (IOException e) {
            System.out.println("Error saving resume: " + e.getMessage());
        }
    }
}