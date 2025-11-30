package model.elements;

import com.googlecode.lanterna.graphics.TextGraphics;
import model.Position;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

public class ElementTest {

    // Classe concreta para podermos testar a abstract
    private static class TestElement extends Element {
        boolean drawCalled = false;

        public TestElement() { super(); }
        public TestElement(int x, int y) { super(x, y); }
        public TestElement(int x, int y, Sprite sprite) { super(x, y, sprite); }

//        @Override
//        public void draw(TextGraphics graphics) {
//            drawCalled = true; // Marca que foi chamada
//        }
    }

    @Test
    void testDefaultConstructorSetsDefaultPosition() {
        Element e = new TestElement();

        assertEquals(0, e.getPosition().getX());
        assertEquals(0, e.getPosition().getY());
    }

    @Test
    void testParameterizedConstructorSetsPosition() {
        Element e = new TestElement(5, 7);

        assertEquals(5, e.getPosition().getX());
        assertEquals(7, e.getPosition().getY());
    }

    @Test
    void testParameterizedConstructorSetsPositionAndSprite() {
        Sprite sprite = mock(Sprite.class);
        Element e = new TestElement(5, 7, sprite);

        assertEquals(5, e.getPosition().getX());
        assertEquals(7, e.getPosition().getY());
        assertEquals(sprite, e.getSprite());
    }

    @Test
    void testSetPositionWorks() {
        Element e = new TestElement();
        Position p = new Position(10, 20);

        e.setPosition(p);

        assertEquals(10, e.getPosition().getX());
        assertEquals(20, e.getPosition().getY());
    }

    @Test
    void testSetAndGetSprite() {
        Element e = new TestElement();
        Sprite sprite = mock(Sprite.class);

        e.setSprite(sprite);

        assertEquals(sprite, e.getSprite());
    }

//    @Test
//    void testDrawMethodIsCalled() {
//        TestElement e = new TestElement();
//        TextGraphics graphics = mock(TextGraphics.class);
//
//        e.draw(graphics);
//
//        assertTrue(e.drawCalled); // A nossa flag confirma se o método foi executado
//    }
//
//    @Test
//    void testDrawReceivesGraphicsParameter() {
//        TestElement e = new TestElement();
//        TextGraphics graphics = mock(TextGraphics.class);
//
//        e.draw(graphics);
//
//        // Verificar que pelo menos o método draw foi chamado com *algum* graphics
//        // (mesmo que TestElement não use directamente graphics)
//        assertNotNull(graphics);
//    }
}
