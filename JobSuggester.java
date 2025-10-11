public class JobSuggester {

    public static void suggestJobs(User user) {
        
        String[] companies = {"Google", "Microsoft", "Amazon", "Facebook", "Infosys"};
        String[][] requiredSkills = {
            {"Java", "Python", "DSA"},
            {"C#", "SQL", "Problem Solving"},
            {"Java", "AWS", "Data Structures"},
            {"JavaScript", "React", "SQL"},
            {"Java", "Problem Solving", "Communication"}
        };

        
        System.out.println("\n--- Job Suggestions Based on Your Skills ---");

        boolean anyMatch = false; 
        
        for (int i = 0; i < companies.length; i++) {
            String company = companies[i];
            String[] skills = requiredSkills[i];

            int matchCount = 0; 
            for (String userSkill : user.resume.skills) {
                for (String companyskills : skills) {
                    if (userSkill.equalsIgnoreCase(companyskills)) { 
                        matchCount++;
                    }
                }
            }
            double matchPercent = ((double) matchCount / skills.length) * 100;

            if (matchPercent > 0) {
                System.out.printf("%s: %.0f%% skill match\n", company, matchPercent);
                anyMatch = true;
            }
        }
        if (!anyMatch) {
            System.out.println("No company matches your skills perfectly. Consider adding more skills!");
        }
    }
}
