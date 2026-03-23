package com.google.android.material.progressindicator;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
abstract class g {
    b a;

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    protected static class a {
        float a;
        float b;
        int c;
        int d;

        protected a() {
        }
    }

    public g(b bVar) {
        this.a = bVar;
    }

    abstract void a(Canvas canvas, Rect rect, float f, boolean z, boolean z2);

    abstract void b(Canvas canvas, Paint paint, int i, int i2);

    abstract void c(Canvas canvas, Paint paint, a aVar, int i);

    abstract void d(Canvas canvas, Paint paint, float f, float f2, int i, int i2, int i3);

    abstract int e();

    abstract int f();

    void g(Canvas canvas, Rect rect, float f, boolean z, boolean z2) {
        this.a.e();
        a(canvas, rect, f, z, z2);
    }
}
