package androidx.recyclerview.widget;

import android.graphics.Canvas;
import android.view.View;
import defpackage.ix2;
import defpackage.l21;
import defpackage.y02;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
class j implements l21 {
    static final l21 a = new j();

    j() {
    }

    private static float e(RecyclerView recyclerView, View view) {
        int childCount = recyclerView.getChildCount();
        float f = 0.0f;
        for (int i = 0; i < childCount; i++) {
            View childAt = recyclerView.getChildAt(i);
            if (childAt != view) {
                float w = ix2.w(childAt);
                if (w > f) {
                    f = w;
                }
            }
        }
        return f;
    }

    @Override // defpackage.l21
    public void a(View view) {
        int i = y02.a;
        Object tag = view.getTag(i);
        if (tag instanceof Float) {
            ix2.y0(view, ((Float) tag).floatValue());
        }
        view.setTag(i, null);
        view.setTranslationX(0.0f);
        view.setTranslationY(0.0f);
    }

    @Override // defpackage.l21
    public void d(Canvas canvas, RecyclerView recyclerView, View view, float f, float f2, int i, boolean z) {
        if (z) {
            int i2 = y02.a;
            if (view.getTag(i2) == null) {
                Float valueOf = Float.valueOf(ix2.w(view));
                ix2.y0(view, e(recyclerView, view) + 1.0f);
                view.setTag(i2, valueOf);
            }
        }
        view.setTranslationX(f);
        view.setTranslationY(f2);
    }

    @Override // defpackage.l21
    public void b(View view) {
    }

    @Override // defpackage.l21
    public void c(Canvas canvas, RecyclerView recyclerView, View view, float f, float f2, int i, boolean z) {
    }
}
