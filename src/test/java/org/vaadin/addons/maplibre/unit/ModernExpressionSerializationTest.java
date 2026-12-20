package org.vaadin.addons.maplibre.unit;

import in.virit.color.HexColor;
import in.virit.color.RgbColor;
import org.junit.jupiter.api.Test;
import org.vaadin.addons.maplibre.LinePaint;
import org.vaadin.addons.maplibre.dto.CircleLayerDefinition;
import org.vaadin.addons.maplibre.dto.CirclePaint;
import org.vaadin.addons.maplibre.dto.SymbolLayerDefinition;
import org.vaadin.addons.maplibre.dto.SymbolLayout;
import org.vaadin.addons.maplibre.dto.SymbolPaint;
import org.vaadin.addons.maplibre.dto.expressions.All;
import org.vaadin.addons.maplibre.dto.expressions.CaseExpression;
import org.vaadin.addons.maplibre.dto.expressions.Coalesce;
import org.vaadin.addons.maplibre.dto.expressions.Concat;
import org.vaadin.addons.maplibre.dto.expressions.EqualTo;
import org.vaadin.addons.maplibre.dto.expressions.Get;
import org.vaadin.addons.maplibre.dto.expressions.GreaterThan;
import org.vaadin.addons.maplibre.dto.expressions.GreaterThanOrEqualTo;
import org.vaadin.addons.maplibre.dto.expressions.Has;
import org.vaadin.addons.maplibre.dto.expressions.InList;
import org.vaadin.addons.maplibre.dto.expressions.Interpolate;
import org.vaadin.addons.maplibre.dto.expressions.LessThan;
import org.vaadin.addons.maplibre.dto.expressions.LessThanOrEqualTo;
import org.vaadin.addons.maplibre.dto.expressions.Literal;
import org.vaadin.addons.maplibre.dto.expressions.Not;
import org.vaadin.addons.maplibre.dto.expressions.NotEqualTo;
import org.vaadin.addons.maplibre.dto.expressions.NumberFormat;
import org.vaadin.addons.maplibre.dto.expressions.Step;
import org.vaadin.addons.maplibre.dto.expressions.ToStringExpression;
import org.vaadin.addons.maplibre.dto.expressions.When;
import org.vaadin.addons.maplibre.dto.expressions.Zoom;
import org.vaadin.addons.maplibre.dto.expressions.ZoomStep;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;

/**
 * Exact JSON of the expressions in the modern (non-legacy) expression syntax, and of the
 * DTO properties that accept them.
 */
public class ModernExpressionSerializationTest {

    @Test
    void getHasLiteralZoom() {
        assertEquals("[\"get\",\"depth\"]", new Get("depth").toString());
        assertEquals("[\"has\",\"direction\"]", new Has("direction").toString());
        assertEquals("[\"literal\",[1,2,3]]", new Literal(List.of(1, 2, 3)).toString());
        assertEquals("[\"zoom\"]", new Zoom().toString());
    }

    @Test
    void inList() {
        assertEquals("[\"in\",[\"get\",\"symbol\"],[\"literal\",[\"a\",\"b\"]]]",
                new InList(new Get("symbol"), "a", "b").toString());
        assertEquals("[\"in\",[\"get\",\"depth\"],[\"literal\",[2,3]]]",
                InList.property("depth", List.of(2, 3)).toString());
    }

    @Test
    void not() {
        assertEquals("[\"!\",[\"in\",[\"get\",\"s\"],[\"literal\",[\"a\"]]]]",
                new Not(InList.property("s", List.of("a"))).toString());
    }

    @Test
    void coalesceAndComparisons() {
        Coalesce depth = new Coalesce(new Get("drval1"), -1);
        assertEquals("[\"coalesce\",[\"get\",\"drval1\"],-1]", depth.toString());
        assertEquals("[\">=\",[\"coalesce\",[\"get\",\"drval1\"],-1],20]", new GreaterThanOrEqualTo(depth, 20).toString());
        assertEquals("[\"==\",[\"get\",\"kl\"],38511]", new EqualTo(new Get("kl"), 38511).toString());
        assertEquals("[\"!=\",[\"get\",\"kl\"],\"x\"]", new NotEqualTo(new Get("kl"), "x").toString());
        assertEquals("[\">\",[\"get\",\"a\"],1]", new GreaterThan(new Get("a"), 1).toString());
        assertEquals("[\"<\",[\"get\",\"a\"],1]", new LessThan(new Get("a"), 1).toString());
        assertEquals("[\"<=\",[\"get\",\"a\"],1.5]", new LessThanOrEqualTo(new Get("a"), 1.5).toString());
    }

    @Test
    void modernExpressionsInsideAll() {
        assertEquals("[\"all\",[\"has\",\"a\"],[\"!\",[\"has\",\"b\"]]]",
                new All(new Has("a"), new Not(new Has("b"))).toString());
    }

    @Test
    void toStringAndConcat() {
        assertEquals("[\"to-string\",[\"get\",\"nopeus\"]]", new ToStringExpression(new Get("nopeus")).toString());
        assertEquals("[\"concat\",[\"to-string\",[\"get\",\"nopeus\"]],\" km/h\"]",
                new Concat(new ToStringExpression(new Get("nopeus")), " km/h").toString());
    }

    @Test
    void numberFormat() {
        assertEquals("[\"number-format\",[\"get\",\"suunta\"],"
                        + "{\"locale\":\"fi\",\"min-fraction-digits\":1,\"max-fraction-digits\":1}]",
                new NumberFormat(new Get("suunta")).locale("fi").fractionDigits(1).toString());
        assertEquals("[\"number-format\",[\"get\",\"p\"],{\"currency\":\"EUR\",\"max-fraction-digits\":2}]",
                new NumberFormat(new Get("p")).currency("EUR").maxFractionDigits(2).toString());
        assertEquals("[\"number-format\",1,{}]", new NumberFormat(1).toString());
    }

    @Test
    void step() {
        assertEquals("[\"step\",[\"zoom\"],\"a\",14,\"b\"]", Step.zoom("a").from(14, "b").toString());
        assertEquals("[\"step\",[\"zoom\"],[\"get\",\"x\"],14.5,[\"concat\",\"y\",\"z\"]]",
                Step.zoom(new Get("x")).from(14.5, new Concat("y", "z")).toString());
        assertEquals("[\"step\",[\"get\",\"d\"],0,10,1,20,2]",
                new Step(new Get("d"), 0).from(10, 1).from(20, 2).toString());
    }

    @Test
    void caseWithModernConditions() {
        CaseExpression c = new CaseExpression("default",
                new When(new EqualTo(new Get("valaistu"), "K"), "lit"),
                new When(new Get("flag"), "flagged"));
        assertEquals("[\"case\",[\"==\",[\"get\",\"valaistu\"],\"K\"],\"lit\",[\"get\",\"flag\"],\"flagged\",\"default\"]",
                c.toString());
    }

    @Test
    void stepWithCaseOutput() {
        var text = Step.zoom(new Concat(new ToStringExpression(new Get("n")), " km/h"))
                .from(14, new CaseExpression(new Concat("a"), new When(new Get("f"), new Concat("b"))));
        assertEquals("[\"step\",[\"zoom\"],[\"concat\",[\"to-string\",[\"get\",\"n\"]],\" km/h\"],14,"
                + "[\"case\",[\"get\",\"f\"],[\"concat\",\"b\"],[\"concat\",\"a\"]]]", text.toString());
    }

    @Test
    void interpolateWithColorsAndExponentialBase() {
        assertEquals("[\"interpolate\",[\"linear\"],[\"zoom\"],6,\"#023e9c\",11,\"#80fffe\"]",
                Interpolate.linear().zoom(new ZoomStep(6, HexColor.of("#023E9C")),
                        new ZoomStep(11, HexColor.of("#80FFFE"))).toString().toLowerCase());
        assertEquals("[\"interpolate\",[\"exponential\",1.4],[\"zoom\"],10,0.8,16,2.5]",
                Interpolate.exponential(1.4).zoom(new ZoomStep(10, 0.8), new ZoomStep(16, 2.5)).toString());
    }

    @Test
    void symbolLayoutWithExpressions() {
        SymbolLayout layout = new SymbolLayout();
        layout.setSymbolPlacement(SymbolLayout.SymbolPlacement.line);
        layout.setSymbolSpacing(600);
        layout.setTextField(new Concat(new Get("a"), "°"));
        layout.setTextOffset(0, -0.8);
        layout.setTextKeepUpright(false);
        layout.setIconImage(new CaseExpression("b", new When(new Has("x"), "a")));
        assertEquals("{\"icon-image\":[\"case\",[\"has\",\"x\"],\"a\",\"b\"],\"symbol-placement\":\"line\","
                + "\"symbol-spacing\":600.0,\"text-field\":[\"concat\",[\"get\",\"a\"],\"°\"],"
                + "\"text-keep-upright\":false,\"text-offset\":[0.0,-0.8]}", layout.toString());
        SymbolLayout plain = new SymbolLayout();
        plain.setTextField("{name}");
        plain.setIconImage("icon");
        assertEquals("{\"icon-image\":\"icon\",\"text-field\":\"{name}\"}", plain.toString());
    }

    @Test
    void symbolPaintColors() {
        SymbolPaint paint = new SymbolPaint();
        paint.setTextColor(HexColor.of("#ff0000"));
        paint.setTextHaloColor(new RgbColor(255, 255, 255, 0.8));
        paint.setTextHaloWidth(1.5);
        assertEquals("{\"text-color\":\"#ff0000\",\"text-halo-color\":\"rgb(255 255 255 / 0.80)\","
                + "\"text-halo-width\":1.5}", paint.toString());
    }

    @Test
    void circlePaintWithExpressions() {
        CirclePaint paint = new CirclePaint();
        paint.setCircleColor(new CaseExpression(new RgbColor(255, 0, 0),
                new When(new InList(new Get("s"), "a"), new RgbColor(0, 255, 0))));
        paint.setCircleRadius(Interpolate.exponential(1.55).zoom(new ZoomStep(6, 0.5), new ZoomStep(20, 40)));
        paint.setCircleStrokeColor(HexColor.of("#000080"));
        paint.setCircleStrokeWidth(1.5);
        assertEquals("{\"circle-color\":[\"case\",[\"in\",[\"get\",\"s\"],[\"literal\",[\"a\"]]],\"rgb(0 255 0)\",\"rgb(255 0 0)\"],"
                + "\"circle-radius\":[\"interpolate\",[\"exponential\",1.55],[\"zoom\"],6,0.5,20,40],"
                + "\"circle-stroke-color\":\"#000080\",\"circle-stroke-width\":1.5}", paint.toString());
    }

    @Test
    void layerWithModernFilterAndDashedLine() {
        CircleLayerDefinition circle = new CircleLayerDefinition("c");
        circle.setFilter(new Not(InList.property("s", List.of("a", "b"))));
        assertEquals("{\"filter\":[\"!\",[\"in\",[\"get\",\"s\"],[\"literal\",[\"a\",\"b\"]]]],\"id\":\"c\",\"type\":\"circle\"}",
                circle.toString());
        LinePaint line = new LinePaint(new RgbColor(0, 120, 0, 0.9));
        line.setLineDasharray(6, 4);
        assertEquals("{\"line-color\":\"rgb(0 120 0 / 0.90)\",\"line-dasharray\":[6,4]}", line.toString());
        SymbolLayerDefinition symbol = new SymbolLayerDefinition("s");
        symbol.setMinZoom(12);
        assertEquals("{\"id\":\"s\",\"minzoom\":12,\"type\":\"symbol\"}", symbol.toString());
    }
}
