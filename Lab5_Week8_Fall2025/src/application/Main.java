package application;
	
import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.*;
import javafx.stage.Stage;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.io.FileInputStream;


public class Main extends Application {
	@Override
	public void start(Stage primaryStage) {
       
        BorderPane mainPane = new BorderPane();
        
        
        HBox topHBox = createTopSection();
        
        
        HBox bottomHBox = createBottomSection();
        
        
        VBox centerContent = createCenterSection();
        
        
        mainPane.setTop(topHBox);
        mainPane.setBottom(bottomHBox);
        mainPane.setCenter(centerContent);
        
        // Create scene and stage
        Scene scene = new Scene(mainPane, 800, 700);
        primaryStage.setTitle("Employment Application");
        primaryStage.setScene(scene);
        primaryStage.show();
    }
    
    private HBox createTopSection() {
        HBox topHBox = new HBox();
        topHBox.setAlignment(Pos.CENTER);
        topHBox.setPadding(new Insets(10));
        topHBox.setStyle("-fx-border-color: #cccccc; -fx-border-width: 0 0 1 0;");
        
       
        ImageView imageView = new ImageView();
        try {
        	FileInputStream inputStream = new FileInputStream("images/Tennis.jpg");
            Image image = new Image(inputStream);
           
            
            imageView.setImage(image);
            imageView.setFitWidth(500);
            imageView.setFitHeight(150);
            imageView.setPreserveRatio(true);
            
        } catch (Exception e) {
            
            System.out.println("Error loading image: " + e.getMessage());
            Label imageLabel = new Label("Favorite Sport Image - File not found: images/image.jpg");
            imageLabel.setStyle("-fx-font-size: 16; -fx-text-fill: red;");
            topHBox.getChildren().add(imageLabel);
            return topHBox;
        }
        
        topHBox.getChildren().add(imageView);
        return topHBox;
    }
    
    private HBox createBottomSection() {
        HBox bottomHBox = new HBox();
        bottomHBox.setAlignment(Pos.CENTER);
        bottomHBox.setPadding(new Insets(10));
        bottomHBox.setStyle("-fx-border-color: #cccccc; -fx-border-width: 1 0 0 0;");
        
        
        LocalDate today = LocalDate.now();
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("EEEE, MMMM d, yyyy");
        String formattedDate = today.format(formatter);
        
        Label dateLabel = new Label("Today's Date: " + formattedDate);
        dateLabel.setStyle("-fx-font-size: 14; -fx-font-weight: bold;");
        
        bottomHBox.getChildren().add(dateLabel);
        return bottomHBox;
    }
    
    private VBox createCenterSection() {
        VBox formContainer = new VBox(20);
        formContainer.setPadding(new Insets(20));
        formContainer.setStyle("-fx-background-color: #f5f5f5;");
        
        
        Label titleLabel = new Label("Employment Application Form");
        titleLabel.setStyle("-fx-font-size: 24; -fx-font-weight: bold; -fx-text-fill: #333;");
        
        
        GridPane formGrid = new GridPane();
        formGrid.setVgap(15);
        formGrid.setHgap(15);
        formGrid.setPadding(new Insets(10));
        
        
        Label firstNameLabel = new Label("First name *");
        TextField firstNameField = new TextField();
        firstNameField.setPrefWidth(200);
        
        Label lastNameLabel = new Label("Last name *");
        TextField lastNameField = new TextField();
        lastNameField.setPrefWidth(200);
        
        formGrid.add(firstNameLabel, 0, 0);
        formGrid.add(firstNameField, 1, 0);
        formGrid.add(lastNameLabel, 2, 0);
        formGrid.add(lastNameField, 3, 0);
        
        
        Label emailLabel = new Label("Email *");
        TextField emailField = new TextField();
        emailField.setPrefWidth(450);
        GridPane.setColumnSpan(emailField, 3);
        formGrid.add(emailLabel, 0, 1);
        formGrid.add(emailField, 1, 1);
        
       
        Label portfolioLabel = new Label("Portfolio website");
        TextField portfolioField = new TextField();
        portfolioField.setPrefWidth(450);
        portfolioField.setPromptText("http://");
        GridPane.setColumnSpan(portfolioField, 3);
        formGrid.add(portfolioLabel, 0, 2);
        formGrid.add(portfolioField, 1, 2);
        
       
        Label positionLabel = new Label("Position you are applying for *");
        TextField positionField = new TextField();
        positionField.setPrefWidth(450);
        GridPane.setColumnSpan(positionField, 3);
        formGrid.add(positionLabel, 0, 3);
        formGrid.add(positionField, 1, 3);
        
       
        Label salaryLabel = new Label("Salary requirements");
        TextField salaryField = new TextField();
        salaryField.setPrefWidth(200);
        
        Label startDateLabel = new Label("When can you start?");
        TextField startDateField = new TextField();
        startDateField.setPrefWidth(200);
        
        formGrid.add(salaryLabel, 0, 4);
        formGrid.add(salaryField, 1, 4);
        formGrid.add(startDateLabel, 2, 4);
        formGrid.add(startDateField, 3, 4);
        
        
        Label phoneLabel = new Label("Phone *");
        TextField phoneField = new TextField();
        phoneField.setPrefWidth(200);
        
        Label faxLabel = new Label("Fax");
        TextField faxField = new TextField();
        faxField.setPrefWidth(200);
        
        formGrid.add(phoneLabel, 0, 5);
        formGrid.add(phoneField, 1, 5);
        formGrid.add(faxLabel, 2, 5);
        formGrid.add(faxField, 3, 5);
        
        
        Label relocateLabel = new Label("Are you willing to relocate?");
        ToggleGroup relocateGroup = new ToggleGroup();
        
        HBox relocateBox = new HBox(10);
        RadioButton yesButton = new RadioButton("Yes");
        yesButton.setToggleGroup(relocateGroup);
        yesButton.setSelected(true);
        
        RadioButton noButton = new RadioButton("No");
        noButton.setToggleGroup(relocateGroup);
        
        RadioButton notSureButton = new RadioButton("Not sure");
        notSureButton.setToggleGroup(relocateGroup);
        
        relocateBox.getChildren().addAll(yesButton, noButton, notSureButton);
        
        formGrid.add(relocateLabel, 0, 6);
        formGrid.add(relocateBox, 1, 6);
        GridPane.setColumnSpan(relocateBox, 3);
        
        
        Label companyLabel = new Label("Last company you worked for");
        TextField companyField = new TextField();
        companyField.setPrefWidth(450);
        GridPane.setColumnSpan(companyField, 3);
        formGrid.add(companyLabel, 0, 7);
        formGrid.add(companyField, 1, 7);
        
        
        Label referenceLabel = new Label("Reference / Comments / Questions");
        TextArea referenceArea = new TextArea();
        referenceArea.setPrefRowCount(4);
        referenceArea.setPrefWidth(450);
        GridPane.setColumnSpan(referenceArea, 3);
        formGrid.add(referenceLabel, 0, 8);
        formGrid.add(referenceArea, 1, 8);
        
        
        Button sendButton = new Button("Send Application");
        sendButton.setStyle("-fx-font-size: 16; -fx-font-weight: bold; -fx-background-color: #4CAF50; -fx-text-fill: white;");
        sendButton.setPrefWidth(200);
        sendButton.setPrefHeight(40);
        
       
        sendButton.setOnAction(e -> {
            System.out.println("Application Sent");
            
            Alert alert = new Alert(Alert.AlertType.INFORMATION);
            alert.setTitle("Application Sent");
            alert.setHeaderText(null);
            alert.setContentText("Your application has been sent successfully!");
            alert.showAndWait();
        });
        
        HBox buttonContainer = new HBox();
        buttonContainer.setAlignment(Pos.CENTER);
        buttonContainer.getChildren().add(sendButton);
        
        
        formContainer.getChildren().addAll(titleLabel, formGrid, buttonContainer);
        
        return formContainer;
    }
	
	public static void main(String[] args) {
		launch(args);
	}
}
