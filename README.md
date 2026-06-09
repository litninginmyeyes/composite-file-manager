# Файловый менеджер

Лабораторная работа по дисциплине **Технологии программирования**.  
Тема: **Паттерн проектирования «Компоновщик»** (Composite)

---

## Описание

Файловый менеджер с древовидной структурой файлов и папок. Паттерн Компоновщик позволяет работать с одиночными файлами и группами файлов (папками) через единый интерфейс — размер считается одинаково для файла и для папки с вложенными элементами.

---

## Архитектура

### Паттерн «Компоновщик»

Паттерн позволяет работать с иерархиями объектов как с объектами одного типа. Клиент не знает что перед ним — одиночный объект или группа.

```
Component (abstract)
├── File (лист)      — хранит имя и размер
└── Folder (контейнер) — хранит список дочерних элементов
```

**Преимущество:** метод `getSize()` работает одинаково для файла и папки. Папка рекурсивно считает размер всех вложенных элементов.

### Структура классов

```
src/main/java/org/example/task13/
├── Component.java        # Абстрактный базовый класс
├── File.java             # Лист — одиночный файл
├── Folder.java           # Контейнер — папка с вложенными элементами
├── ComponentException.java # Исключение для неподдерживаемых операций
├── HelloController.java  # Контроллер JavaFX
└── HelloApplication.java # Точка входа

src/main/resources/org/example/task13/
├── files.properties      # Начальная структура файлов и папок
└── hello-view.fxml       # Интерфейс приложения

src/test/java/org/example/task13/
└── FolderTest.java       # Unit-тесты
```

---

## Ключевые классы

### Component — абстрактный базовый класс

```java
public abstract class Component {
    protected double size;
    protected String name;

    public abstract void add(Component component) throws ComponentException;
    public abstract void remove(Component component) throws ComponentException;
    public abstract Component getChild(int index) throws ComponentException;
    public abstract double getSize();
    public abstract String display();

    public String getName() { return name; }
}
```

### File — лист дерева

```java
public class File extends Component {
    @Override
    public double getSize() { return size; } // просто возвращает размер

    @Override
    public void add(Component c) throws ComponentException {
        throw new ComponentException(); // файл не может содержать другие элементы
    }
}
```

### Folder — контейнер

```java
public class Folder extends Component {
    private ArrayList<Component> items = new ArrayList<>();

    @Override
    public double getSize() {
        double sum = 0;
        for (Component item : items) sum += item.getSize(); // рекурсивный подсчёт
        return sum;
    }
}
```

---

## Ресурсный файл

Начальная структура загружается из `files.properties`:

```properties
file1.name=document.txt
file1.size=150.0
file2.name=photo.jpg
file2.size=200.0
folder1.name=Documents
folder2.name=Music
```

---

## Use-Case диаграмма
![Use Case диаграмма](img.png)

---

## Сценарий прецедента: Пользователь добавляет файл в папку

| Поле | Описание |
|------|----------|
| **Название** | Добавление файла |
| **Актор** | Пользователь |
| **Цель** | Добавить новый файл в выбранную папку |
| **Предусловие** | Приложение запущено, в дереве выбрана папка |
| **Постусловие** | Файл добавлен в дерево, размер папки пересчитан |

### Основной сценарий

| № | Действие |
|---|----------|
| 1 | Пользователь выбирает папку в дереве `TreeView` |
| 2 | Пользователь нажимает кнопку «+ Файл» |
| 3 | Система создаёт новый объект `File` с размером 50 КБ |
| 4 | Система добавляет файл в модель через `folder.add(newFile)` |
| 5 | Система добавляет узел в дерево через `buildTreeItem()` |
| 6 | `TreeView` обновляется — новый файл отображается в дереве |
| 7 | Размер родительской папки автоматически пересчитывается |

### Альтернативный сценарий

| № | Действие |
|---|----------|
| 1а | Пользователь выбрал файл вместо папки → кнопка «+ Файл» не выполняет действие (только папка может содержать элементы) |
| 1б | Ничего не выбрано → действие не выполняется |

---

## Unit-тесты

```java
@Test
public void testFolderSize() throws ComponentException {
    Folder folder = new Folder("Документы");
    folder.add(new File(150.0, "document.txt"));
    folder.add(new File(200.0, "photo.jpg"));
    assertEquals(350.0, folder.getSize()); // сумма файлов
}

@Test
public void testNestedFolderSize() throws ComponentException {
    Folder inner = new Folder("Рабочие");
    inner.add(new File(100.0, "report.docx"));
    Folder outer = new Folder("Документы");
    outer.add(new File(150.0, "photo.jpg"));
    outer.add(inner);
    assertEquals(250.0, outer.getSize()); // рекурсивный подсчёт
}

@Test
public void testFileAddThrowsException() {
    File file = new File(100.0, "document.txt");
    assertThrows(ComponentException.class, () ->
        file.add(new File(50.0, "other.txt")));
}
```

---

## Запуск

### Требования
- Java 21
- JavaFX 21
- Maven

### Сборка и запуск
```bash
mvn clean javafx:run
```
