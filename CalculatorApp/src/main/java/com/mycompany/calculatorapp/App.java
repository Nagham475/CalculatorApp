package com.mycompany.calculatorapp;

import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.TextArea;
import javafx.scene.control.TextField;
import javafx.scene.control.Label;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.scene.text.Font;
import javafx.scene.text.FontWeight;
import javafx.stage.Stage;
import javafx.scene.paint.Color;

public class App extends Application {

    private TextField num1Field;
    private TextField num2Field;
    private TextField resultField;
    private TextArea historyArea;
    private StringBuilder history;
    private VBox historySection; // جعلنا الحاوية متغيراً عاماً للتحكم في ظهورها

    @Override
    public void start(Stage primaryStage) {
        history = new StringBuilder();

        BorderPane root = new BorderPane();
        root.setStyle("-fx-background-color: #f5f5f5;");

        // الجزء العلوي: العنوان
        root.setTop(createTitleBox());

        // الجزء الأوسط: مكونات الحاسبة
        root.setCenter(createCalculatorBox());

        Scene scene = new Scene(root, 500, 700);
        primaryStage.setTitle("JavaFX Calculator With History");
        primaryStage.setScene(scene);
        primaryStage.show();
    }

    private VBox createTitleBox() {
        VBox titleBox = new VBox();
        titleBox.setPadding(new Insets(15));
        titleBox.setStyle("-fx-background-color: #2c3e50;");
        titleBox.setAlignment(Pos.CENTER);

        Label title = new Label("JavaFX Calculator With History");
        title.setFont(Font.font("Arial", FontWeight.BOLD, 20));
        title.setTextFill(Color.WHITE);

        titleBox.getChildren().add(title);
        return titleBox;
    }

    private VBox createCalculatorBox() {
        VBox mainBox = new VBox(15);
        mainBox.setPadding(new Insets(20));
        mainBox.setStyle("-fx-background-color: #ecf0f1;");

        mainBox.getChildren().addAll(
                createInputSection(),
                createButtonsSection(),
                createResultSection(),
                createHistorySection() // هذا الجزء سيكون مخفياً في البداية
        );

        return mainBox;
    }

    private VBox createInputSection() {
        VBox inputBox = new VBox(10);
        inputBox.setStyle("-fx-border-color: #bdc3c7; -fx-border-radius: 5; -fx-background-color: white; -fx-padding: 15;");

        num1Field = new TextField("2");
        num2Field = new TextField("0");

        inputBox.getChildren().addAll(
                createFieldRow("Number 1:", num1Field),
                createFieldRow("Number 2:", num2Field)
        );

        return inputBox;
    }

    private HBox createFieldRow(String labelText, TextField field) {
        HBox row = new HBox(10);
        row.setAlignment(Pos.CENTER_LEFT);
        Label label = new Label(labelText);
        label.setMinWidth(80);
        field.setPrefWidth(250);
        row.getChildren().addAll(label, field);
        return row;
    }

    private VBox createButtonsSection() {
        VBox buttonsBox = new VBox(10);
        buttonsBox.setStyle("-fx-border-color: #bdc3c7; -fx-border-radius: 5; -fx-background-color: white; -fx-padding: 15;");

        GridPane grid = new GridPane();
        grid.setHgap(15);
        grid.setVgap(10);
        grid.setAlignment(Pos.CENTER);

        String[] ops = {"+", "-", "*", "/"};
        for (int i = 0; i < ops.length; i++) {
            final String op = ops[i];
            Button btn = createOperatorButton(op);
            btn.setOnAction(e -> performOperation(op));
            grid.add(btn, i, 0);
        }

        buttonsBox.getChildren().add(grid);
        return buttonsBox;
    }

    private Button createOperatorButton(String text) {
        Button btn = new Button(text);
        btn.setPrefSize(90, 50);
        btn.setStyle("-fx-background-color: #3498db; -fx-text-fill: white; -fx-font-weight: bold; -fx-font-size: 16;");
        btn.setOnMouseEntered(e -> btn.setStyle("-fx-background-color: #2980b9; -fx-text-fill: white; -fx-font-weight: bold; -fx-font-size: 16;"));
        btn.setOnMouseExited(e -> btn.setStyle("-fx-background-color: #3498db; -fx-text-fill: white; -fx-font-weight: bold; -fx-font-size: 16;"));
        return btn;
    }

    private VBox createResultSection() {
        VBox resultBox = new VBox(10);
        resultBox.setStyle("-fx-border-color: #bdc3c7; -fx-border-radius: 5; -fx-background-color: white; -fx-padding: 15;");

        resultField = new TextField();
        resultField.setEditable(false);
        resultField.setPrefHeight(45);
        resultField.setStyle("-fx-font-size: 16; -fx-background-color: #f9f9f9;");

        HBox actionButtons = new HBox(15);
        actionButtons.setAlignment(Pos.CENTER);

        Button clearBtn = createActionButton("Clear", "#e74c3c");
        clearBtn.setOnAction(e -> clearFields());

        Button historyBtn = createActionButton("History", "#27ae60");
        
        // منطق إظهار وإخفاء السجل عند الضغط
        historyBtn.setOnAction(e -> {
            boolean isVisible = historySection.isVisible();
            historySection.setVisible(!isVisible);
            historySection.setManaged(!isVisible); // يزيل المساحة عند الإخفاء
        });

        actionButtons.getChildren().addAll(clearBtn, historyBtn);
        resultBox.getChildren().addAll(new Label("Result:"), resultField, actionButtons);

        return resultBox;
    }

    private VBox createHistorySection() {
        historySection = new VBox(8);
        historySection.setStyle("-fx-border-color: #bdc3c7; -fx-border-radius: 5; -fx-background-color: white; -fx-padding: 15;");
        
        // إعدادات الإخفاء الأولية
        historySection.setVisible(false);
        historySection.setManaged(false);

        Label label = new Label("History Log:");
        label.setFont(Font.font("Arial", FontWeight.BOLD, 14));

        historyArea = new TextArea();
        historyArea.setEditable(false);
        historyArea.setPrefRowCount(6);

        historySection.getChildren().addAll(label, historyArea);
        return historySection;
    }

    private Button createActionButton(String text, String color) {
        Button btn = new Button(text);
        btn.setPrefSize(140, 40);
        btn.setStyle("-fx-background-color: " + color + "; -fx-text-fill: white; -fx-font-weight: bold;");
        return btn;
    }

    private void performOperation(String operator) {
        try {
            double n1 = Double.parseDouble(num1Field.getText());
            double n2 = Double.parseDouble(num2Field.getText());
            double result = 0;

            if (operator.equals("/") && n2 == 0) {
                resultField.setText("Error: Division by zero");
                return;
            }

            switch (operator) {
                case "+": result = n1 + n2; break;
                case "-": result = n1 - n2; break;
                case "*": result = n1 * n2; break;
                case "/": result = n1 / n2; break;
            }

            resultField.setText(String.format("%.2f", result));
            
            String entry = String.format("%.1f %s %.1f = %.2f", n1, operator, n2, result);
            history.insert(0, entry + "\n");
            historyArea.setText(history.toString());

        } catch (NumberFormatException e) {
            resultField.setText("Error: Invalid Input");
        }
    }

    private void clearFields() {
        num1Field.setText("");
        num2Field.setText("");
        resultField.setText("");
        history.setLength(0);
        historyArea.setText("");
    }

    public static void main(String[] args) {
        launch(args);
    }
}