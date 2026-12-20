package org.vaadin.addons.maplibre.unit;

import in.virit.color.HexColor;
import org.junit.jupiter.api.Test;
import org.vaadin.addons.maplibre.dto.BackgroundPaint;
import org.vaadin.addons.maplibre.dto.SymbolLayout;
import org.vaadin.addons.maplibre.dto.expressions.Add;
import org.vaadin.addons.maplibre.dto.expressions.All;
import org.vaadin.addons.maplibre.dto.expressions.Any;
import org.vaadin.addons.maplibre.dto.expressions.Coalesce;
import org.vaadin.addons.maplibre.dto.expressions.Divide;
import org.vaadin.addons.maplibre.dto.expressions.EqualTo;
import org.vaadin.addons.maplibre.dto.expressions.Equals;
import org.vaadin.addons.maplibre.dto.expressions.Floor;
import org.vaadin.addons.maplibre.dto.expressions.GeometryType;
import org.vaadin.addons.maplibre.dto.expressions.Get;
import org.vaadin.addons.maplibre.dto.expressions.Has;
import org.vaadin.addons.maplibre.dto.expressions.Match;
import org.vaadin.addons.maplibre.dto.expressions.Modulo;
import org.vaadin.addons.maplibre.dto.expressions.Multiply;
import org.vaadin.addons.maplibre.dto.expressions.Round;
import org.vaadin.addons.maplibre.dto.expressions.Step;
import org.vaadin.addons.maplibre.dto.expressions.Subtract;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNull;

/**
 * Exact JSON of the expressions and properties needed by the terrain map style: match,
 * geometry-type, arithmetic, text rotation and the background paint.
 */
public class TerrainStyleApiTest {

    @Test
    void matchWithSingleLabelsArraysAndFallback() {
        assertEquals("[\"match\",[\"get\",\"kohdeluokka\"],32612,\"#bbd897\",32800,\"#FDF27C\",\"#FFD980\"]",
                new Match(new Get("kohdeluokka")).when(32612, "#bbd897").when(32800, "#FDF27C")
                        .otherwise("#FFD980").toString());
        assertEquals("[\"match\",[\"get\",\"k\"],[32411,32412],\"red\",[1,2,3],\"yellow\",\"gray\"]",
                new Match(new Get("k")).whenAny(List.of(32411, 32412), "red")
                        .whenAny(List.of(1, 2, 3), "yellow").otherwise("gray").toString());
    }

    @Test
    void matchWithExpressionInputAndOutputs() {
        assertEquals("[\"match\",[\"floor\",[\"/\",[\"get\",\"k\"],10]],[4222,4224],\"#aaaaaa\",4223,"
                        + "[\"get\",\"c\"],\"#333333\"]",
                new Match(new Floor(new Divide(new Get("k"), 10)))
                        .whenAny(List.of(4222, 4224), "#aaaaaa").when(4223, new Get("c"))
                        .otherwise("#333333").toString());
        assertEquals("[\"match\",[\"get\",\"s\"],\"a\",1,0]",
                new Match(new Get("s")).when("a", 1).otherwise(0).toString());
    }

    @Test
    void geometryType() {
        assertEquals("[\"geometry-type\"]", new GeometryType().toString());
        assertEquals("[\"==\",[\"geometry-type\"],\"Polygon\"]",
                new EqualTo(new GeometryType(), "Polygon").toString());
    }

    @Test
    void arithmetic() {
        assertEquals("[\"+\",1,2,[\"get\",\"a\"]]", new Add(1, 2, new Get("a")).toString());
        assertEquals("[\"*\",[\"coalesce\",[\"get\",\"korkeus\"],0],1000]",
                new Multiply(new Coalesce(new Get("korkeus"), 0), 1000).toString());
        assertEquals("[\"*\",2,3]", new Multiply(2, 3).toString());
        assertEquals("[\"-\",[\"get\",\"a\"],90]", new Subtract(new Get("a"), 90).toString());
        assertEquals("[\"-\",[\"get\",\"a\"]]", new Subtract(new Get("a")).toString());
        assertEquals("[\"/\",[\"get\",\"a\"],1000]", new Divide(new Get("a"), 1000).toString());
        assertEquals("[\"%\",[\"get\",\"a\"],20000]", new Modulo(new Get("a"), 20000).toString());
        assertEquals("[\"round\",[\"/\",[\"get\",\"a\"],1000]]",
                new Round(new Divide(new Get("a"), 1000)).toString());
        assertEquals("[\"floor\",1.5]", new Floor(1.5).toString());
    }

    @Test
    void fractionalFactor() {
        assertEquals("[\"*\",[\"get\",\"suunta\"],-0.005729577951308232]",
                new Multiply(new Get("suunta"), -180 / (Math.PI * 10000)).toString());
    }

    @Test
    void allAndAnyAcceptModernExpressions() {
        assertEquals("[\"all\",[\"==\",[\"geometry-type\"],\"Polygon\"],[\"==\",[\"%\",[\"get\",\"a\"],5000],0]]",
                new All(new EqualTo(new GeometryType(), "Polygon"),
                        new EqualTo(new Modulo(new Get("a"), 5000), 0)).toString());
        assertEquals("[\"any\",[\"has\",\"a\"],[\"==\",[\"get\",\"b\"],1]]",
                new Any(new Has("a"), new EqualTo(new Get("b"), 1)).toString());
        // the legacy matchers still work
        assertEquals("[\"any\",[\"==\",\"DRVAL1\",\"0\"]]", new Any(new Equals("DRVAL1", "0")).toString());
    }

    @Test
    void textRotateAndMaxAngle() {
        SymbolLayout layout = new SymbolLayout();
        layout.setTextRotate(180);
        assertEquals("{\"text-rotate\":180}", layout.toString());
        assertEquals(180, layout.getTextRotate());

        layout = new SymbolLayout();
        layout.setTextRotate(12.5);
        assertEquals("{\"text-rotate\":12.5}", layout.toString());

        layout = new SymbolLayout();
        layout.setTextRotate(new Subtract(new Multiply(new Coalesce(new Get("suunta"), 0), 2), 90));
        layout.setTextMaxAngle(30);
        assertEquals("{\"text-max-angle\":30.0,"
                + "\"text-rotate\":[\"-\",[\"*\",[\"coalesce\",[\"get\",\"suunta\"],0],2],90]}", layout.toString());
        assertNull(layout.getTextRotate());
        assertEquals(30.0, layout.getTextMaxAngle());

        assertEquals("{}", new SymbolLayout().toString());
    }

    @Test
    void iconRotateWithExpression() {
        SymbolLayout layout = new SymbolLayout();
        layout.setIconRotate(new Multiply(new Modulo(new Coalesce(new Get("mtk_id"), 0), 4), 90));
        layout.setIconRotationAlignment(SymbolLayout.TextRotationAlignment.map);
        layout.setTextKeepUpright(false);
        assertEquals("{\"icon-rotate\":[\"*\",[\"%\",[\"coalesce\",[\"get\",\"mtk_id\"],0],4],90],"
                + "\"icon-rotation-alignment\":\"map\",\"text-keep-upright\":false}", layout.toString());
    }

    @Test
    void backgroundPaint() {
        BackgroundPaint paint = new BackgroundPaint();
        paint.setBackgroundColor(Step.zoom("#dceacc").from(12, HexColor.of("#EEF5E6")));
        assertEquals("{\"background-color\":[\"step\",[\"zoom\"],\"#dceacc\",12,\"#eef5e6\"]}",
                paint.toString().toLowerCase());

        paint = new BackgroundPaint();
        paint.setBackgroundColor("#dceacc");
        paint.setBackgroundOpacity(0.5);
        paint.setBackgroundPattern("meri:kuvio");
        assertEquals("{\"background-color\":\"#dceacc\",\"background-opacity\":0.5,"
                + "\"background-pattern\":\"meri:kuvio\"}", paint.toString());

        assertEquals("{\"background-color\":\"#eef5e6\"}",
                new BackgroundPaint(HexColor.of("#EEF5E6")).toString().toLowerCase());
        assertEquals("{\"background-opacity\":[\"get\",\"o\"]}", opacityExpression().toString());
    }

    private static BackgroundPaint opacityExpression() {
        BackgroundPaint paint = new BackgroundPaint();
        paint.setBackgroundOpacity(new Get("o"));
        return paint;
    }

    @Test
    void stepWithRawBaseValueReadFromTheStyle() {
        // the original color of a layer read with getStyleLayers is a raw JSON value, e.g. an expression
        List<Object> raw = List.of("interpolate", List.of("linear"), List.of("zoom"), 5, "red", 10, "blue");
        assertEquals("[\"step\",[\"zoom\"],[\"interpolate\",[\"linear\"],[\"zoom\"],5,\"red\",10,\"blue\"],12,\"white\"]",
                Step.zoom(raw).from(12, "white").toString());
    }
}
