package androidx.recyclerview.widget;

import android.graphics.Canvas;
import android.view.View;
import defpackage.ab3;
import defpackage.b71;
import defpackage.ia2;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
class j implements b71 {
    static final b71 a = new j();

    j() {
    }

    private static float e(RecyclerView recyclerView, View view) {
        int childCount = recyclerView.getChildCount();
        float f = 0.0f;
        for (int i = 0; i < childCount; i++) {
            View childAt = recyclerView.getChildAt(i);
            if (childAt != view) {
                float u = ab3.u(childAt);
                if (u > f) {
                    f = u;
                }
            }
        }
        return f;
    }

    @Override // defpackage.b71
    public void a(View view) {
        int i = ia2.a;
        Object tag = view.getTag(i);
        if (tag instanceof Float) {
            ab3.p0(view, ((Float) tag).floatValue());
        }
        view.setTag(i, null);
        view.setTranslationX(0.0f);
        view.setTranslationY(0.0f);
    }

    @Override // defpackage.b71
    public void d(Canvas canvas, RecyclerView recyclerView, View view, float f, float f2, int i, boolean z) {
        if (z) {
            int i2 = ia2.a;
            if (view.getTag(i2) == null) {
                Float valueOf = Float.valueOf(ab3.u(view));
                ab3.p0(view, e(recyclerView, view) + 1.0f);
                view.setTag(i2, valueOf);
            }
        }
        view.setTranslationX(f);
        view.setTranslationY(f2);
    }

    @Override // defpackage.b71
    public void b(View view) {
    }

    @Override // defpackage.b71
    public void c(Canvas canvas, RecyclerView recyclerView, View view, float f, float f2, int i, boolean z) {
    }
}
