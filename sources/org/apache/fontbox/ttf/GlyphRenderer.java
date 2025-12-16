package org.apache.fontbox.ttf;

import java.awt.geom.GeneralPath;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;

/* loaded from: DocToolkit-0.0.1-SNAPSHOT.jar:BOOT-INF/lib/fontbox-2.0.30.jar:org/apache/fontbox/ttf/GlyphRenderer.class */
class GlyphRenderer {
    private static final Log LOG = LogFactory.getLog((Class<?>) GlyphRenderer.class);
    private GlyphDescription glyphDescription;

    GlyphRenderer(GlyphDescription glyphDescription) {
        this.glyphDescription = glyphDescription;
    }

    public GeneralPath getPath() {
        Point[] points = describe(this.glyphDescription);
        return calculatePath(points);
    }

    private Point[] describe(GlyphDescription gd) {
        int endPtIndex = 0;
        int endPtOfContourIndex = -1;
        Point[] points = new Point[gd.getPointCount()];
        int i = 0;
        while (i < points.length) {
            if (endPtOfContourIndex == -1) {
                endPtOfContourIndex = gd.getEndPtOfContours(endPtIndex);
            }
            boolean endPt = endPtOfContourIndex == i;
            if (endPt) {
                endPtIndex++;
                endPtOfContourIndex = -1;
            }
            points[i] = new Point(gd.getXCoordinate(i), gd.getYCoordinate(i), (gd.getFlags(i) & 1) != 0, endPt);
            i++;
        }
        return points;
    }

    private GeneralPath calculatePath(Point[] points) {
        GeneralPath path = new GeneralPath();
        int start = 0;
        int len = points.length;
        for (int p = 0; p < len; p++) {
            if (points[p].endOfContour) {
                Point firstPoint = points[start];
                Point lastPoint = points[p];
                List<Point> contour = new ArrayList<>();
                for (int q = start; q <= p; q++) {
                    contour.add(points[q]);
                }
                if (points[start].onCurve) {
                    contour.add(firstPoint);
                } else if (points[p].onCurve) {
                    contour.add(0, lastPoint);
                } else {
                    Point pmid = midValue(firstPoint, lastPoint);
                    contour.add(0, pmid);
                    contour.add(pmid);
                }
                moveTo(path, contour.get(0));
                int j = 1;
                int clen = contour.size();
                while (j < clen) {
                    Point pnow = contour.get(j);
                    if (pnow.onCurve) {
                        lineTo(path, pnow);
                    } else if (contour.get(j + 1).onCurve) {
                        quadTo(path, pnow, contour.get(j + 1));
                        j++;
                    } else {
                        quadTo(path, pnow, midValue(pnow, contour.get(j + 1)));
                    }
                    j++;
                }
                path.closePath();
                start = p + 1;
            }
        }
        return path;
    }

    private void moveTo(GeneralPath path, Point point) {
        path.moveTo(point.f270x, point.f271y);
        if (LOG.isTraceEnabled()) {
            LOG.trace("moveTo: " + String.format(Locale.US, "%d,%d", Integer.valueOf(point.f270x), Integer.valueOf(point.f271y)));
        }
    }

    private void lineTo(GeneralPath path, Point point) {
        path.lineTo(point.f270x, point.f271y);
        if (LOG.isTraceEnabled()) {
            LOG.trace("lineTo: " + String.format(Locale.US, "%d,%d", Integer.valueOf(point.f270x), Integer.valueOf(point.f271y)));
        }
    }

    private void quadTo(GeneralPath path, Point ctrlPoint, Point point) {
        path.quadTo(ctrlPoint.f270x, ctrlPoint.f271y, point.f270x, point.f271y);
        if (LOG.isTraceEnabled()) {
            LOG.trace("quadTo: " + String.format(Locale.US, "%d,%d %d,%d", Integer.valueOf(ctrlPoint.f270x), Integer.valueOf(ctrlPoint.f271y), Integer.valueOf(point.f270x), Integer.valueOf(point.f271y)));
        }
    }

    private int midValue(int a, int b) {
        return a + ((b - a) / 2);
    }

    private Point midValue(Point point1, Point point2) {
        return new Point(midValue(point1.f270x, point2.f270x), midValue(point1.f271y, point2.f271y));
    }

    /* loaded from: DocToolkit-0.0.1-SNAPSHOT.jar:BOOT-INF/lib/fontbox-2.0.30.jar:org/apache/fontbox/ttf/GlyphRenderer$Point.class */
    private static class Point {

        /* renamed from: x */
        private int f270x;

        /* renamed from: y */
        private int f271y;
        private boolean onCurve;
        private boolean endOfContour;

        Point(int xValue, int yValue, boolean onCurveValue, boolean endOfContourValue) {
            this.f270x = 0;
            this.f271y = 0;
            this.onCurve = true;
            this.endOfContour = false;
            this.f270x = xValue;
            this.f271y = yValue;
            this.onCurve = onCurveValue;
            this.endOfContour = endOfContourValue;
        }

        Point(int xValue, int yValue) {
            this(xValue, yValue, true, false);
        }

        public String toString() {
            Locale locale = Locale.US;
            Object[] objArr = new Object[4];
            objArr[0] = Integer.valueOf(this.f270x);
            objArr[1] = Integer.valueOf(this.f271y);
            objArr[2] = this.onCurve ? "onCurve" : "";
            objArr[3] = this.endOfContour ? "endOfContour" : "";
            return String.format(locale, "Point(%d,%d,%s,%s)", objArr);
        }
    }
}
