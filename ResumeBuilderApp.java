import java.io.*;
import java.util.*; 

class Resume {
    String fullName;
    String email;
    String phone;
    String summary; 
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
            int choice = sc.nextInt();
            sc.nextLine();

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
        saveResumeToTxt(newUser);
        System.out.println("Sign Up successful!");
    }

    static void login() {
        System.out.print("Enter username: ");
        String username = sc.nextLine();
        System.out.print("Enter password: ");
        String password = sc.nextLine();

        if (userData.containsKey(username) && userData.get(username).password.equals(password)) {
            System.out.println("Login successful! Welcome " + username);
            userMenu(username);
        } else {
            System.out.println("Login failed!");
        }
    }

    static void userMenu(String username) {
        User user = userData.get(username);
        Resume resume = user.resume;

        while (true) {
            System.out.println("\n--- Resume Menu ---");
            System.out.println("1. Add Personal Info");
            System.out.println("2. Add Summary / Objective");
            System.out.println("3. Add Education");
            System.out.println("4. Add Experience");
            System.out.println("5. Add Skills");
            System.out.println("6. Add Projects");
            System.out.println("7. Add Certifications");
            System.out.println("8. Add Achievements");
            System.out.println("9. Add Extracurriculars");
            System.out.println("10. Add Social / Coding Profiles"); 
            System.out.println("11. Logout");
            System.out.print("Choose an option: ");
            int choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {
                case 1 -> addPersonalInfo(resume, user);
                case 2 -> addSummary(resume, user);
                case 3 -> addEducation(resume, user);
                case 4 -> addExperience(resume, user);
                case 5 -> addSkills(resume, user);
                case 6 -> addProjects(resume, user);
                case 7 -> addCertifications(resume, user);
                case 8 -> addAchievements(resume, user);
                case 9 -> addExtracurriculars(resume, user);
                case 10 -> addSocialProfiles(resume, user); 
                case 11 -> {
                    System.out.println("Logging out...");
                    saveResumeToTxt(user);
                    return;
                }
                default -> System.out.println("Invalid option!");
            }
        }
    }

    static void addPersonalInfo(Resume resume, User user) {
        System.out.print("Full Name: ");
        resume.fullName = sc.nextLine();
        System.out.print("Email: ");
        resume.email = sc.nextLine();
        System.out.print("Phone: ");
        resume.phone = sc.nextLine();
        saveResumeToTxt(user);
        System.out.println("Personal info added!");
    }

    static void addSummary(Resume resume, User user) {
        System.out.print("Enter career summary/objective: ");
        resume.summary = sc.nextLine();
        saveResumeToTxt(user);
        System.out.println("Summary added!");
    }

    static void addEducation(Resume resume, User user) {
        System.out.print("Enter degree or course: ");
        String edu = sc.nextLine();
        resume.education.add(edu);
        saveResumeToTxt(user);
        System.out.println("Education added!");
    }

    static void addExperience(Resume resume, User user) {
        System.out.print("Enter company/role: ");
        String exp = sc.nextLine();
        resume.experience.add(exp);
        saveResumeToTxt(user);
        System.out.println("Experience added!");
    }

    static void addSkills(Resume resume, User user) {
        System.out.print("Enter skill: ");
        String skill = sc.nextLine();
        resume.skills.add(skill);
        saveResumeToTxt(user);
        System.out.println("Skill added!");
    }

    static void addProjects(Resume resume, User user) {
        System.out.print("Enter project title/description: ");
        String project = sc.nextLine();
        resume.projects.add(project);
        saveResumeToTxt(user);
        System.out.println("Project added!");
    }

    static void addCertifications(Resume resume, User user) {
        System.out.print("Enter certification/course: ");
        String cert = sc.nextLine();
        resume.certifications.add(cert);
        saveResumeToTxt(user);
        System.out.println("Certification added!");
    }

    static void addAchievements(Resume resume, User user) {
        System.out.print("Enter achievement/award: ");
        String ach = sc.nextLine();
        resume.achievements.add(ach);
        saveResumeToTxt(user);
        System.out.println("Achievement added!");
    }

    static void addExtracurriculars(Resume resume, User user) {
        System.out.print("Enter extracurricular activity: ");
        String extra = sc.nextLine();
        resume.extracurriculars.add(extra);
        saveResumeToTxt(user);
        System.out.println("Extracurricular activity added!");
    }

    // NEW: Add Social / Coding Profiles
    static void addSocialProfiles(Resume resume, User user) {
        System.out.print("Enter LinkedIn profile link: ");
        resume.linkedin = sc.nextLine();

        System.out.print("Enter GitHub profile link: ");
        resume.github = sc.nextLine();

        System.out.print("Enter coding platform name (e.g., LeetCode, Codeforces): ");
        resume.codingPlatformName = sc.nextLine();

        System.out.print("Enter " + resume.codingPlatformName + " profile link: ");
        resume.codingPlatformLink = sc.nextLine();

        saveResumeToTxt(user);
        System.out.println("Social / coding profiles added!");
    }


    static void saveResumeToTxt(User user) {
        try {
            File folder = new File(DATA_FOLDER);
            if (!folder.exists()) folder.mkdir();

            try (BufferedWriter bw = new BufferedWriter(new FileWriter(DATA_FOLDER + "/" + user.username + ".txt"))) {
                Resume r = user.resume;
                bw.write("===== Resume =====\n");
                bw.write("Name: " + (r.fullName != null ? r.fullName : "") + "\n");
                bw.write("Email: " + (r.email != null ? r.email : "") + "\n");
                bw.write("Phone: " + (r.phone != null ? r.phone : "") + "\n\n");

                if (r.summary != null && !r.summary.isEmpty()) {
                    bw.write("Summary:\n" + r.summary + "\n\n");
                }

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

                // NEW: Social / Coding Profiles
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
