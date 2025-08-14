import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;

class Voter {
    private String voterId;
    private String name;
    private boolean hasVoted;

    public Voter(String voterId, String name) {
        this.voterId = voterId;
        this.name = name;
        this.hasVoted = false;
    }

    public String getVoterId() {
        return voterId;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public boolean hasVoted() {
        return hasVoted;
    }

    public void setHasVoted(boolean hasVoted) {
        this.hasVoted = hasVoted;
    }
}

class Candidate {
    private String candidateId;
    private String name;
    private int votes;

    public Candidate(String candidateId, String name) {
        this.candidateId = candidateId;
        this.name = name;
        this.votes = 0;
    }

    public String getCandidateId() {
        return candidateId;
    }

    public String getName() {
        return name;
    }

    public int getVotes() {
        return votes;
    }

    public void incrementVotes() {
        this.votes++;
    }
}

class Admin {
    private String adminId;
    private String password;

    public Admin(String adminId, String password) {
        this.adminId = adminId;
        this.password = password;
    }

    public String getAdminId() {
        return adminId;
    }

    public String getPassword() {
        return password;
    }
}

public class VotingSystem {
    private Map<String, Voter> voters;
    private Map<String, Candidate> candidates;
    private Admin admin;

    public VotingSystem() {
        this.voters = new HashMap<>();
        this.candidates = new HashMap<>();
        this.admin = new Admin("admin", "123");
    }

    public void addVoter(Voter voter) {
        voters.put(voter.getVoterId(), voter);
    }

    public void addCandidate(Candidate candidate) {
        candidates.put(candidate.getCandidateId(), candidate);
    }

    public boolean vote(String voterId, String candidateId) {
        Voter voter = voters.get(voterId);
        Candidate candidate = candidates.get(candidateId);

        if (voter == null) {
            System.out.println("Voter ID not found.");
            return false;
        }

        if (candidate == null) {
            System.out.println("Candidate ID not found.");
            return false;
        }

        if (voter.hasVoted()) {
            System.out.println("Voter has already voted.");
            return false;
        }

        voter.setHasVoted(true);
        candidate.incrementVotes();
        System.out.println("Vote cast successfully!");
        return true;
    }

    public void showResults() {
        System.out.println("Election Results:");
        for (Candidate candidate : candidates.values()) {
            System.out.println(candidate.getName() + " : " + candidate.getVotes() + " votes");
        }
    }

    public boolean authenticateAdmin(String adminId, String password) {
        return admin.getAdminId().equals(adminId) && admin.getPassword().equals(password);
    }

    public boolean updateVoterInfo(String voterId, String newName) {
        Voter voter = voters.get(voterId);
        if (voter != null) {
            voter.setName(newName);
            System.out.println("Voter information updated successfully.");
            return true;
        } else {
            System.out.println("Voter ID not found.");
            return false;
        }
    }

    public boolean removeVoter(String voterId) {
        if (voters.remove(voterId) != null) {
            System.out.println("Voter removed successfully.");
            return true;
        } else {
            System.out.println("Voter ID not found.");
            return false;
        }
    }

    public boolean removeCandidate(String candidateId) {
        if (candidates.remove(candidateId) != null) {
            System.out.println("Candidate removed successfully.");
            return true;
        } else {
            System.out.println("Candidate ID not found.");
            return false;
        }
    }

    public void showMenu() {
        Scanner scanner = new Scanner(System.in);
        while (true) {
            System.out.println("1. Admin Login");
            System.out.println("2. Voter Login");
            System.out.println("3. Exit");
            System.out.print("Enter your choice: ");
            int choice = scanner.nextInt();
            scanner.nextLine(); // Consume newline

            switch (choice) {
                case 1:
                    System.out.print("Enter Admin ID: ");
                    String adminId = scanner.nextLine();
                    System.out.print("Enter Admin Password: ");
                    String adminPassword = scanner.nextLine();
                    if (authenticateAdmin(adminId, adminPassword)) {
                        adminMenu(scanner);
                    } else {
                        System.out.println("Invalid Admin credentials.");
                    }
                    break;
                case 2:
                    System.out.print("Enter Voter ID: ");
                    String voterId = scanner.nextLine();
                    voterMenu(scanner, voterId);
                    break;
                case 3:
                    System.out.println("Exiting...");
                    return;
                default:
                    System.out.println("Invalid choice. Please try again.");
            }
        }
    }

    private void adminMenu(Scanner scanner) {
        while (true) {
            System.out.println("Admin Menu:");
            System.out.println("1. Add Voter");
            System.out.println("2. Add Candidate");
            System.out.println("3. Remove Voter");
            System.out.println("4. Remove Candidate");
            System.out.println("5. Show Results");
            System.out.println("6. Logout");
            System.out.print("Enter your choice: ");
            int choice = scanner.nextInt();
            scanner.nextLine(); 

            switch (choice) {
                case 1:
                    System.out.print("Enter Voter ID: ");
                    String voterId = scanner.nextLine();
                    System.out.print("Enter Voter Name: ");
                    String voterName = scanner.nextLine();
                    addVoter(new Voter(voterId, voterName));
                    System.out.println("Voter added successfully.");
                    break;
                case 2:
                    System.out.print("Enter Candidate ID: "+"[C1:BJP,C2:CONGRESS]");
                    String candidateId = scanner.nextLine();
                    System.out.print("Enter Candidate Name: ");
                    String candidateName = scanner.nextLine();
                    addCandidate(new Candidate(candidateId, candidateName));
                    System.out.println("Candidate added successfully.");
                    break;
                case 3:
                    System.out.print("Enter Voter ID to remove: ");
                    String removeVoterId = scanner.nextLine();
                    removeVoter(removeVoterId);
                    break;
                case 4:
                    System.out.print("Enter Candidate ID to remove: ");
                    String removeCandidateId = scanner.nextLine();
                    removeCandidate(removeCandidateId);
                    break;
                case 5:
                    showResults();
                    break;
                case 6:
                    System.out.println("Logging out...");
                    return;
                default:
                    System.out.println("Invalid choice. Please try again.");
            }
        }
    }

    private void voterMenu(Scanner scanner, String voterId) {
        while (true) {
            System.out.println("Voter Menu:");
            System.out.println("1. Vote");
            System.out.println("2. Update Info");
            System.out.println("3. Logout");
            System.out.print("Enter your choice: ");
            int choice = scanner.nextInt();
            scanner.nextLine(); // Consume newline

            switch (choice) {
                case 1:
                    System.out.print("Enter Candidate ID:[C1->bjp and C2->congress]:");
                    String candidateId = scanner.nextLine();
                    vote(voterId, candidateId);
                    break;
                case 2:
                    System.out.print("Enter new name: ");
                    String newName = scanner.nextLine();
                    updateVoterInfo(voterId, newName);
                    break;
                case 3:
                    System.out.println("Logging out...");
                    return;
                default:
                    System.out.println("Invalid choice. Please try again.");
            }
        }
    }

    public static void main(String[] args) {
        VotingSystem votingSystem = new VotingSystem();

        // Sample data
        votingSystem.addVoter(new Voter("V1", "Arvind"));
        votingSystem.addVoter(new Voter("V2", "rohit"));
       
        votingSystem.addCandidate(new Candidate("C1", "BJP"));
        votingSystem.addCandidate(new Candidate("C2", "CONGRESS"));

        votingSystem.showMenu();
    }
}