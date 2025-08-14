import beans.StudentDetails;
import beans.StudentScoreDetail;
import net.sf.jasperreports.engine.*;
import net.sf.jasperreports.engine.data.JRBeanCollectionDataSource;
import net.sf.jasperreports.engine.util.JRLoader;

import java.util.*;

public class App {
    public  static void main(String[] args) {

        String jasperFilePath = "C:\\Users\\Fredy FEZEU\\JaspersoftWorkspace\\JasperReportTutorial\\Demo01.jasper"
                ;
        String  modelPath = "src/main/resources/studentcard.jasper";

        // STEP 1:

        try {
            JasperReport jasperReport = (JasperReport) JRLoader.loadObjectFromFile(jasperFilePath);

            // ces donnees peuvent provenir de n'import quelles sources de données
            // Liste des étudiants avec détails
            List<StudentDetails> studentDetailList = new ArrayList<>();
            studentDetailList.add(new StudentDetails(
                    "Alice Johnson",
                    "Dr. Smith",
                    "3rd Year",
                    "Jan 2025 - Jun 2025"
            ));
            /*
            studentDetailList.add(new StudentDetails(
                    "Bob Williams",
                    "Prof. Martin",
                    "2nd Year",
                    "Feb 2025 - Jul 2025"
            ));
            studentDetailList.add(new StudentDetails(
                    "Charlie Brown",
                    "Dr. Anderson",
                    "Final Year",
                    "Mar 2025 - Aug 2025"
            ));*/

            // Liste des scores des étudiants
            List<StudentScoreDetail> studentScoreDetailList = new ArrayList<>();
            studentScoreDetailList.add(new StudentScoreDetail(
                    "Mathematics",
                    100.0,
                    92.0
            ));
            studentScoreDetailList.add(new StudentScoreDetail(
                    "Physics",
                    100.0,
                    85.0
            ));
            studentScoreDetailList.add(new StudentScoreDetail(
                    "Computer Science",
                    100.0,
                    98.0
            ));
            studentScoreDetailList.add(new StudentScoreDetail(
                    "Chemistry",
                    100.0,
                    88.0
            ));

            studentScoreDetailList.add(new StudentScoreDetail(
                    "English Literature",
                    100.0,
                    91.0
            ));


            // STEP 2
            JRBeanCollectionDataSource dataSource = new JRBeanCollectionDataSource(studentDetailList);

            JRBeanCollectionDataSource tableDataSource = new JRBeanCollectionDataSource(studentScoreDetailList);


            // Step 3 : create map object  to store params

            Map<String, Object> params = new HashMap<>();

            params.put("TABLE_DATA_SOURCE", tableDataSource);

            // Step 4 : Jasper Print Object

            JasperPrint jasperPrint = JasperFillManager.fillReport(jasperReport, params, dataSource);

            // Step 5 :
            JasperExportManager.exportReportToPdfFile(jasperPrint, "src/main/resources/studentcards.pdf");

            System.out.println("Report generated Successfully...");

        } catch (JRException e) {
           System.out.println(e.getMessage());
        }
    }
}
