package org.example.task13;

import javafx.fxml.FXML;
import javafx.scene.control.*;
import java.util.ResourceBundle;

public class HelloController {

    @FXML private TreeView<Component> fileTree;
    @FXML private Label nameLabel;
    @FXML private Label sizeLabel;

    public void initialize() {
        ResourceBundle bundle = ResourceBundle.getBundle("org.example.task13.files");

        File file1 = new File(Double.parseDouble(bundle.getString("file1.size")), bundle.getString("file1.name"));
        File file2 = new File(Double.parseDouble(bundle.getString("file2.size")), bundle.getString("file2.name"));
        File file3 = new File(Double.parseDouble(bundle.getString("file3.size")), bundle.getString("file3.name"));
        File file4 = new File(Double.parseDouble(bundle.getString("file4.size")), bundle.getString("file4.name"));

        Folder folder1 = new Folder(bundle.getString("folder1.name"));
        Folder folder2 = new Folder(bundle.getString("folder2.name"));
        Folder folder3 = new Folder(bundle.getString("folder3.name"));

        try {
            folder1.add(file1);
            folder1.add(file2);
            folder2.add(file3);
            folder2.add(file4);
        } catch (ComponentException e) {
            e.printStackTrace();
        }

        Folder root = new Folder("Мой компьютер");
        try {
            root.add(folder1);
            root.add(folder2);
            root.add(folder3);
        } catch (ComponentException e) {
            e.printStackTrace();
        }

        TreeItem<Component> rootItem = new TreeItem<>(root);
        rootItem.setExpanded(true);
        rootItem.getChildren().add(buildTreeItem(folder1));
        rootItem.getChildren().add(buildTreeItem(folder2));
        rootItem.getChildren().add(buildTreeItem(folder3));

        fileTree.setCellFactory(tv -> new TreeCell<>() {
            @Override
            protected void updateItem(Component item, boolean empty) {
                super.updateItem(item, empty);
                if (empty || item == null) {
                    setText(null);
                } else {
                    setText(item.display());
                }
            }
        });

        fileTree.setRoot(rootItem);

        fileTree.getSelectionModel().selectedItemProperty().addListener(
                (observable, oldValue, newValue) -> {
                    if (newValue != null) {
                        Component selected = newValue.getValue();
                        nameLabel.setText("Название: " + selected.getName());
                        sizeLabel.setText(String.format("Размер: %.2f КБ", selected.getSize()));
                    }
                }
        );
    }

    private TreeItem<Component> buildTreeItem(Component component) {
        TreeItem<Component> item = new TreeItem<>(component);
        item.setExpanded(true);

        if (component instanceof Folder folder) {
            int i = 0;
            while (true) {
                try {
                    Component child = folder.getChild(i);
                    item.getChildren().add(buildTreeItem(child));
                    i++;
                } catch (Exception e) {
                    break;
                }
            }
        }
        return item;
    }

    @FXML
    public void onAddFile() {
        TreeItem<Component> selected = fileTree.getSelectionModel().getSelectedItem();
        if (selected == null) return;

        if (selected.getValue() instanceof Folder folder) {
            File newFile = new File(50.0, "новый_файл.txt");
            try {
                folder.add(newFile);
                selected.getChildren().add(buildTreeItem(newFile));
                fileTree.refresh();
            } catch (ComponentException e) {
                e.printStackTrace();
            }
        }
    }

    @FXML
    public void onAddFolder() {
        TreeItem<Component> selected = fileTree.getSelectionModel().getSelectedItem();
        if (selected == null) return;

        if (selected.getValue() instanceof Folder parentFolder) {
            Folder newFolder = new Folder("Новая папка");
            try {
                parentFolder.add(newFolder);
                selected.getChildren().add(buildTreeItem(newFolder));
                fileTree.refresh();
            } catch (ComponentException e) {
                e.printStackTrace();
            }
        }
    }

    @FXML
    public void onDelete() {
        TreeItem<Component> selected = fileTree.getSelectionModel().getSelectedItem();
        if (selected == null || selected.getParent() == null) return;

        TreeItem<Component> parent = selected.getParent();
        if (parent.getValue() instanceof Folder parentFolder) {
            try {
                parentFolder.remove(selected.getValue());
                parent.getChildren().remove(selected);
                fileTree.refresh();
            } catch (ComponentException e) {
                e.printStackTrace();
            }
        }
    }
}