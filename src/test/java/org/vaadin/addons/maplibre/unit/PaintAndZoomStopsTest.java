package org.vaadin.addons.maplibre.unit;

import in.virit.color.HexColor;
import org.junit.jupiter.api.Test;
import org.vaadin.addons.maplibre.FillPaint;
import org.vaadin.addons.maplibre.LineLayout;
import org.vaadin.addons.maplibre.LinePaint;
import org.vaadin.addons.maplibre.dto.CirclePaint;
import org.vaadin.addons.maplibre.dto.LayoutProperties;
import org.vaadin.addons.maplibre.dto.PaintProperties;
import org.vaadin.addons.maplibre.dto.RasterPaint;
import org.vaadin.addons.maplibre.dto.SymbolPaint;
import org.vaadin.addons.maplibre.dto.SymbolLayout;
import org.vaadin.addons.maplibre.dto.expressions.Get;
import org.vaadin.addons.maplibre.dto.expressions.Interpolate;
import org.vaadin.addons.maplibre.dto.expressions.Zoom;
import org.vaadin.addons.maplibre.dto.expressions.ZoomStep;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertThrows;

/**
 * Exact JSON of the concise zoom stops and of the color/opacity/pattern properties of the paint
 * and layout DTOs.
 */
public class PaintAndZoomStopsTest {

    private static final Interpolate ZOOM_FADE = Interpolate.linear().zoomStops(10, 0, 12, 1);
    private static final String ZOOM_FADE_JSON = "[\"interpolate\",[\"linear\"],[\"zoom\"],10,0,12,1]";

    @Test
    void zoomStops() {
        assertEquals("[\"interpolate\",[\"exponential\",1.4],[\"zoom\"],12,10.0,16,13.0]",
                Interpolate.exponential(1.4).zoomStops(12, 10.0, 16, 13.0).toString());
        assertEquals("[\"interpolate\",[\"linear\"],[\"zoom\"],10.5,\"a\",12,\"b\"]",
                Interpolate.linear().zoomStops(10.5, "a", 12.0, "b").toString());
        assertEquals("[\"interpolate\",[\"linear\"],[\"zoom\"],6,\"#023e9c\",11,[\"get\",\"c\"]]",
                Interpolate.linear().zoomStops(6, HexColor.of("#023E9C"), 11, new Get("c")).toString().toLowerCase());
    }

    @Test
    void zoomStopsSameAsZoomSteps() {
        assertEquals(Interpolate.exponential(1.4).zoom(new ZoomStep(10, 0.8), new ZoomStep(16, 2.5)).toString(),
                Interpolate.exponential(1.4).zoomStops(10, 0.8, 16, 2.5).toString());
    }

    @Test
    void zoomStopsValidation() {
        assertThrows(IllegalArgumentException.class, () -> Interpolate.linear().zoomStops(10, 1, 12));
        assertThrows(IllegalArgumentException.class, () -> Interpolate.linear().zoomStops("10", 1));
        assertThrows(IllegalArgumentException.class, () -> Interpolate.linear().zoomStops(new Zoom(), 1));
    }

    @Test
    void fractionalZoomSteps() {
        assertEquals("[\"interpolate\",[\"linear\"],[\"zoom\"],6.5,0.5,20,40]",
                Interpolate.linear().zoom(new ZoomStep(6.5, 0.5), new ZoomStep(20, 40)).toString());
        assertEquals("[\"interpolate\",[\"linear\"],[\"zoom\"],6.5,\"a\",7,\"b\"]",
                Interpolate.linear().zoom(new ZoomStep(6.5, "a"), new ZoomStep(7.0, "b")).toString());
        assertEquals(6, new ZoomStep(6, 0.5).getZoom());
        assertEquals(6.5, new ZoomStep(6.5, 0.5).getZoomLevel());
    }

    @Test
    void linePaint() {
        LinePaint paint = new LinePaint();
        paint.setLineColor("red");
        paint.setLineWidth(2.0);
        paint.setLineOpacity(0.5);
        paint.setLinePattern("dots");
        assertEquals("{\"line-color\":\"red\",\"line-opacity\":0.5,\"line-pattern\":\"dots\",\"line-width\":2.0}",
                paint.toString());
        paint = new LinePaint();
        paint.setLineColor(HexColor.of("#ff0000"));
        paint.setLineOpacity(ZOOM_FADE);
        paint.setLinePattern(new Get("p"));
        assertEquals("{\"line-color\":\"#ff0000\",\"line-opacity\":" + ZOOM_FADE_JSON
                + ",\"line-pattern\":[\"get\",\"p\"]}", paint.toString());
        paint = new LinePaint();
        paint.setLineColor(new Get("c"));
        assertEquals("{\"line-color\":[\"get\",\"c\"]}", paint.toString());
    }

    @Test
    void lineLayout() {
        LineLayout layout = new LineLayout();
        layout.setLineCap(LineLayout.LineCap.round);
        layout.setLineJoin(LineLayout.LineJoin.bevel);
        assertEquals("{\"line-cap\":\"round\",\"line-join\":\"bevel\"}", layout.toString());
    }

    @Test
    void fillPaint() {
        FillPaint paint = new FillPaint();
        paint.setFillColor("blue");
        paint.setFillOpacity(0.25);
        paint.setFillOutlineColor("#00f");
        paint.setFillPattern("hatch");
        assertEquals("{\"fill-color\":\"blue\",\"fill-opacity\":0.25,\"fill-outline-color\":\"#00f\","
                + "\"fill-pattern\":\"hatch\"}", paint.toString());
        assertEquals(0.25, paint.getFillOpacity());

        paint = new FillPaint();
        paint.setFillColor(new Get("c"));
        paint.setFillOpacity(ZOOM_FADE);
        paint.setFillOutlineColor(HexColor.of("#112233"));
        paint.setFillPattern(new Get("p"));
        assertEquals("{\"fill-color\":[\"get\",\"c\"],\"fill-opacity\":" + ZOOM_FADE_JSON
                + ",\"fill-outline-color\":\"#112233\",\"fill-pattern\":[\"get\",\"p\"]}", paint.toString());
        assertNull(paint.getFillOpacity());

        paint = new FillPaint();
        paint.setFillOutlineColor(new Get("o"));
        assertEquals("{\"fill-outline-color\":[\"get\",\"o\"]}", paint.toString());
        paint = new FillPaint();
        paint.setFillColor(HexColor.of("#010203"));
        assertEquals("{\"fill-color\":\"#010203\"}", paint.toString());
        assertEquals("{\"fill-color\":\"#010203\",\"fill-opacity\":0.5}",
                new FillPaint(HexColor.of("#010203"), 0.5).toString());
    }

    @Test
    void symbolPaint() {
        SymbolPaint paint = new SymbolPaint();
        paint.setTextColor("black");
        paint.setTextHaloColor("white");
        paint.setTextHaloWidth(2);
        paint.setTextOpacity(0.9);
        paint.setIconOpacity(0.8);
        assertEquals("{\"icon-opacity\":0.8,\"text-color\":\"black\",\"text-halo-color\":\"white\","
                + "\"text-halo-width\":2,\"text-opacity\":0.9}", paint.toString());
        assertEquals("black", paint.getTextColor());
        assertEquals("white", paint.getTextHaloColor());
        assertEquals(2, paint.getTextHaloWidth());

        paint = new SymbolPaint();
        paint.setTextColor(new Get("c"));
        paint.setTextHaloColor(new Get("h"));
        paint.setTextHaloWidth(ZOOM_FADE);
        paint.setTextOpacity(ZOOM_FADE);
        paint.setIconOpacity(ZOOM_FADE);
        assertEquals("{\"icon-opacity\":" + ZOOM_FADE_JSON + ",\"text-color\":[\"get\",\"c\"],"
                + "\"text-halo-color\":[\"get\",\"h\"],\"text-halo-width\":" + ZOOM_FADE_JSON
                + ",\"text-opacity\":" + ZOOM_FADE_JSON + "}", paint.toString());
        assertNull(paint.getTextColor());
        assertNull(paint.getTextHaloWidth());
    }

    @Test
    void circlePaint() {
        CirclePaint paint = new CirclePaint();
        paint.setCircleStrokeColor("red");
        paint.setCircleStrokeWidth(2);
        paint.setCircleOpacity(0.5);
        assertEquals("{\"circle-opacity\":0.5,\"circle-stroke-color\":\"red\",\"circle-stroke-width\":2.0}",
                paint.toString());
        assertEquals(2.0, paint.getCircleStrokeWidth());
        assertEquals("red", paint.getCircleStrokeColor());

        paint = new CirclePaint();
        paint.setCircleStrokeColor(new Get("s"));
        paint.setCircleStrokeWidth(ZOOM_FADE);
        paint.setCircleOpacity(ZOOM_FADE);
        assertEquals("{\"circle-opacity\":" + ZOOM_FADE_JSON + ",\"circle-stroke-color\":[\"get\",\"s\"],"
                + "\"circle-stroke-width\":" + ZOOM_FADE_JSON + "}", paint.toString());
        assertNull(paint.getCircleOpacity());
        assertNull(paint.getCircleStrokeColor());

        paint = new CirclePaint();
        paint.setCircleStrokeColor(HexColor.of("#000080"));
        assertEquals("{\"circle-stroke-color\":\"#000080\"}", paint.toString());
    }

    @Test
    void markerInterfaces() {
        PaintProperties[] paints = {new LinePaint(), new FillPaint(), new SymbolPaint(), new CirclePaint(),
                new RasterPaint()};
        LayoutProperties[] layouts = {new LineLayout(), new SymbolLayout()};
        assertEquals(5, paints.length);
        assertEquals(2, layouts.length);
    }
}
