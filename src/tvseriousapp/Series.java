/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package tvseriousapp;

import javax.swing.JOptionPane;
import java.util.ArrayList;

public class Series {
    private final ArrayList<SeriesModel> seriesList = new ArrayList<>();

    // Validate age restriction
    public boolean isValidAge(String ageInput) {
        try {
            int ageNum = Integer.parseInt(ageInput);
            return ageNum >= 2 && ageNum <= 18;
        } catch (NumberFormatException e) {
            return false;
        }
    }

    // Add a series (logic, no GUI)
    public boolean addSeries(String id, String name, String age, String episodes) {
        // Prevent duplicate IDs
        for (SeriesModel s : seriesList) {
            if (s.SeriesId.equals(id)) {
                return false;
            }
        }
        if (!isValidAge(age)) {
            return false;
        }
        seriesList.add(new SeriesModel(id, name, age, episodes));
        return true;
    }

    // Search for a series (logic)
    public SeriesModel searchSeriesById(String id) {
        for (SeriesModel s : seriesList) {
            if (s.SeriesId.equals(id)) {
                return s;
            }
        }
        return null;
    }

    // Update a series (logic)
    public boolean updateSeriesById(String id, String newName, String newAge, String newEpisodes) {
        for (SeriesModel s : seriesList) {
            if (s.SeriesId.equals(id)) {
                if (!isValidAge(newAge)) {
                    return false;
                }
                s.SeriesName = newName;
                s.SeriesAge = newAge;
                s.SeriesNumberOfEpisodes = newEpisodes;
                return true;
            }
        }
        return false;
    }

    // Delete a series (logic)
    public boolean deleteSeriesById(String id) {
        SeriesModel toDelete = null;
        for (SeriesModel s : seriesList) {
            if (s.SeriesId.equals(id)) {
                toDelete = s;
                break;
            }
        }
        if (toDelete != null) {
            seriesList.remove(toDelete);
            return true;
        }
        return false;
    }

    // Return all series (logic)
    public ArrayList<SeriesModel> getAllSeries() {
        return seriesList;
    }

    public void CaptureSeries() {
        JOptionPane.showMessageDialog(null, "CAPTURE A NEW SERIES\n*******************************");

        String id = JOptionPane.showInputDialog("Enter the series id:");

        // Prevent duplicate ID
        for (SeriesModel s : seriesList) {
            if (s.SeriesId.equals(id)) {
                JOptionPane.showMessageDialog(null, "Series with ID " + id + " already exists!");
                return;
            }
        }

        String name = JOptionPane.showInputDialog("Enter the series name:");

        // Validate age
        String age;
        while (true) {
            age = JOptionPane.showInputDialog("Enter the series age restriction:");
            if (isValidAge(age)) {
                break;
            } else {
                JOptionPane.showMessageDialog(null,
                        "You have entered an incorrect series age!!! Please re-enter the series age >>");
            }
        }

        String episodes = JOptionPane.showInputDialog("Enter the number of episodes for " + name + ":");

        addSeries(id, name, age, episodes);
        JOptionPane.showMessageDialog(null, "Series processed successfully!!!");
    }

    public void SearchSeries() {
        String searchId = JOptionPane.showInputDialog("Enter the series id to search:");
        SeriesModel s = searchSeriesById(searchId);

        if (s != null) {
            String details = """
                             -----------------------------------------
                             SERIES ID: """ + s.SeriesId + "\n"
                    + "SERIES NAME: " + s.SeriesName + "\n"
                    + "SERIES AGE RESTRICTION: " + s.SeriesAge + "\n"
                    + "NUMBER OF EPISODES: " + s.SeriesNumberOfEpisodes + "\n"
                    + "-----------------------------------------";
            JOptionPane.showMessageDialog(null, details);
        } else {
            JOptionPane.showMessageDialog(null, "Series with Series Id: " + searchId + " was not found!");
        }
    }

    public void UpdateSeries() {
        String updateId = JOptionPane.showInputDialog("Enter the series id to update:");
        SeriesModel s = searchSeriesById(updateId);

        if (s != null) {
            String newName = JOptionPane.showInputDialog("Enter the series name:", s.SeriesName);

            String newAge;
            while (true) {
                newAge = JOptionPane.showInputDialog("Enter the age restriction:", s.SeriesAge);
                if (isValidAge(newAge)) {
                    break;
                } else {
                    JOptionPane.showMessageDialog(null,
                            "You have entered an incorrect series age!!! Please re-enter the series age >>");
                }
            }

            String newEpisodes = JOptionPane.showInputDialog("Enter the number of episodes:", s.SeriesNumberOfEpisodes);

            updateSeriesById(updateId, newName, newAge, newEpisodes);
            JOptionPane.showMessageDialog(null, "Series updated successfully!");
        } else {
            JOptionPane.showMessageDialog(null, "Series with Series Id: " + updateId + " was not found!");
        }
    }

    public void DeleteSeries() {
        String deleteId = JOptionPane.showInputDialog("Enter the series id to delete:");
        if (deleteSeriesById(deleteId)) {
            JOptionPane.showMessageDialog(null, "Series with Series Id: " + deleteId + " WAS deleted!");
        } else {
            JOptionPane.showMessageDialog(null, "Series with Series Id: " + deleteId + " was not found!");
        }
    }

    public void SeriesReport() {
        if (seriesList.isEmpty()) {
            JOptionPane.showMessageDialog(null, "No series have been captured yet!");
            return;
        }

        StringBuilder report = new StringBuilder();
        int count = 1;
        for (SeriesModel s : seriesList) {
            report.append("Series ").append(count).append("\n")
                  .append("-------------------------------------------\n")
                  .append("SERIES ID: ").append(s.SeriesId).append("\n")
                  .append("SERIES NAME: ").append(s.SeriesName).append("\n")
                  .append("SERIES AGE RESTRICTION: ").append(s.SeriesAge).append("\n")
                  .append("NUMBER OF EPISODES: ").append(s.SeriesNumberOfEpisodes).append("\n")
                  .append("-------------------------------------------\n");
            count++;
        }

        JOptionPane.showMessageDialog(null, report.toString());
    }

    public void ExitSeriesApplication() {
        JOptionPane.showMessageDialog(null, "Exiting application... Goodbye!");
        System.exit(0);
    }
}