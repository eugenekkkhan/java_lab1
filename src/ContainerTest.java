import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;

class ContainerTest {

    private Container container;

    @BeforeEach
    void setUp() {
        container = new Container();
    }

    @Test
    @DisplayName("Добавление элементов увеличивает размер")
    void testAdd() {
        container.add(10);
        container.add(20);
        assertEquals(2, container.getSize());
    }

    @Test
    @DisplayName("Получение элемента по индексу")
    void testGet() {
        container.add(10);
        container.add(20);
        container.add(30);
        assertEquals(10, container.get(0));
        assertEquals(20, container.get(1));
        assertEquals(30, container.get(2));
    }

    @Test
    @DisplayName("Ошибка при неверном индексе")
    void testGetInvalidIndex() {
        container.add(10);
        assertThrows(IndexOutOfBoundsException.class, () -> container.get(5));
        assertThrows(IndexOutOfBoundsException.class, () -> container.get(-1));
    }

    @Test
    @DisplayName("Удаление первого элемента")
    void testDeleteHead() {
        container.add(10);
        container.add(20);
        container.delete(10);
        assertEquals(1, container.getSize());
        assertEquals(20, container.get(0));
    }

    @Test
    @DisplayName("Удаление элемента из середины")
    void testDeleteMiddle() {
        container.add(10);
        container.add(20);
        container.add(30);
        container.delete(20);
        assertEquals(2, container.getSize());
        assertEquals(30, container.get(1));
    }

    @Test
    @DisplayName("Удаление последнего элемента")
    void testDeleteLast() {
        container.add(10);
        container.add(20);
        container.delete(20);
        assertEquals(1, container.getSize());
        assertEquals(10, container.get(0));
    }

    @Test
    @DisplayName("Удаление несуществующего элемента не меняет размер")
    void testDeleteNonExistent() {
        container.add(10);
        container.delete(99);
        assertEquals(1, container.getSize());
    }

    @Test
    @DisplayName("Пустой контейнер имеет нулевой размер")
    void testEmptyContainer() {
        assertEquals(0, container.getSize());
    }
}
