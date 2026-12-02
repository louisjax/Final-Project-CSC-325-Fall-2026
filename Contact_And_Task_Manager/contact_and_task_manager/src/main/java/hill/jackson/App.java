package hill.jackson;

import javafx.application.Application;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.scene.Scene;
import javafx.stage.Stage;
import javafx.scene.control.*;
import javafx.scene.layout.*;
import java.io.IOException;

/**
 * JavaFX App
 */
public class App extends Application {
    private static Scene scene;
    private ListView<Contact> contactList;
    private ObservableList<Contact> contactObserve;
    private ListView<Task> taskList;
    private ObservableList<Task> taskObserve;

    @Override
    public void start(Stage stage) throws IOException {
        Item item = new Item();
        //BorderPane and Scene
        BorderPane b = new BorderPane();
        
        //VBox
        VBox contactLayout = new VBox();
        VBox taskLayout = new VBox();
        //HBox
        HBox loginLayout = new HBox();
        HBox utilityContact = new HBox();
        HBox utilityTask = new HBox();
        HBox buttonCreateContact = new HBox();
        HBox buttonCreateTask = new HBox();
        //Lists

        this.contactObserve = FXCollections.observableArrayList(item.contacts);
        this.taskObserve = FXCollections.observableArrayList(item.tasks);
        
        this.contactList = new ListView<>(contactObserve);
        contactList.setItems(contactObserve);
        this.taskList = new ListView<>(taskObserve);
        taskList.setItems(taskObserve);
        //TextField
        TextField contactName = new TextField("Name");
        TextField contactPhone = new TextField("Phone");
        TextField contactEmail = new TextField("Email");

        TextField taskName = new TextField("Task");
        TextField taskDescription = new TextField("Description");
        //Button
        Button loginContacts = new Button("Contacts");
        Button loginTasks = new Button("Tasks");
        Button backButton = new Button("Logout");
        Button backButton2 = new Button("Logout");
        Button viewTasks = new Button("View Tasks");
        Button deleteContact = new Button("Delete");


        Button viewContact = new Button("View Contacts");
        Button deleteTask = new Button("Delete");


        Button confirmCreateContact = new Button("Confirm");
        Button cancelCreateContact = new Button("Cancel");

        Button confirmCreateTask = new Button("Confirm");
        Button cancelCreateTask = new Button("Cancel");
        //layout setup
        loginLayout.getChildren().addAll(loginContacts, loginTasks);

        utilityContact.getChildren().addAll(viewTasks, deleteContact);
        contactLayout.getChildren().addAll(backButton, utilityContact, contactList, buttonCreateContact);

        utilityTask.getChildren().addAll(viewContact, deleteTask);
        taskLayout.getChildren().addAll(backButton2, utilityTask, taskList, buttonCreateTask);

        buttonCreateContact.getChildren().addAll(contactName, contactPhone, contactEmail, confirmCreateContact, cancelCreateContact);

        buttonCreateTask.getChildren().addAll(taskName, taskDescription, confirmCreateTask, cancelCreateTask);
        
        //Setup buttons
        Scene contacts = new Scene(contactLayout, 640, 480);
        Scene tasks = new Scene(taskLayout, 640, 480);
        Scene login = new Scene(loginLayout, 640, 480);
        loginContacts.setOnAction(e -> {
            stage.setScene(contacts);
        });
        loginTasks.setOnAction(e -> {
            stage.setScene(tasks);
        });
        backButton.setOnAction(e -> {
            stage.setScene(login);
        });
        backButton2.setOnAction(e -> {
            stage.setScene(login);
        });
        viewTasks.setOnAction(e -> {
            stage.setScene(tasks);
        });
        viewContact.setOnAction(e -> {
            stage.setScene(contacts);
        });

        deleteContact.setOnAction(e -> {
            Runnable r = (() -> {
                item.removeItem(this.contactList.getSelectionModel().getSelectedIndex()); 
            });
            Thread t = new Thread(r);
            t.start();   
        });
        deleteTask.setOnAction(e -> {
            Runnable r = (() -> {
                item.removeItem(this.taskList.getSelectionModel().getSelectedIndex());
            });
            Thread t = new Thread(r);
            t.start();
        });

        confirmCreateContact.setOnAction(e -> {
            Runnable r = (() -> {
                Contact c = new Contact(contactName.getText().toString(), contactPhone.getText().toString(), contactEmail.getText().toString());
                item.addContact(c);
                contactObserve.setAll(item.contacts);
                contactName.clear();
                contactPhone.clear();
                contactEmail.clear();
            });
            Thread t = new Thread(r);
            t.start();           
        });
        cancelCreateContact.setOnAction(e -> {
            Runnable r = (() -> {
                contactName.clear();
                contactPhone.clear();
                contactEmail.clear();
            });
            Thread t = new Thread(r);
            t.start();
        });
        confirmCreateTask.setOnAction(e -> {
            Runnable r = (() -> {
                Task t = new Task(taskName.getText().toString(), taskDescription.getText().toString(), false);
                item.addTask(t);
                taskObserve.setAll(item.tasks);
                taskName.clear();
                taskDescription.clear();
            });
            Thread t = new Thread(r);
            t.start();
        });
        cancelCreateTask.setOnAction(e -> {
            Runnable r = (() -> {
                taskName.clear();
                taskDescription.clear();
            });
            Thread t = new Thread(r);
            t.start();
        });
        //startup
        b.setCenter(loginLayout);
        scene = new Scene(b, 480, 360);

        stage.setScene(scene);
        stage.show();
    }

    public static void main(String[] args) {
        launch(args);
    }

}