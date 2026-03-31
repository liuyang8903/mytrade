package com.google.android.material.carousel;

import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import defpackage.gj1;
import defpackage.vj;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public final class h extends c {
    private static final int[] d = {1};
    private static final int[] e = {1, 0};
    private int c = 0;

    @Override // com.google.android.material.carousel.c
    public e g(vj vjVar, View view) {
        boolean z;
        int c = vjVar.c();
        if (vjVar.g()) {
            c = vjVar.b();
        }
        RecyclerView.LayoutParams layoutParams = (RecyclerView.LayoutParams) view.getLayoutParams();
        float f = ((ViewGroup.MarginLayoutParams) layoutParams).topMargin + ((ViewGroup.MarginLayoutParams) layoutParams).bottomMargin;
        float measuredHeight = view.getMeasuredHeight();
        if (vjVar.g()) {
            f = ((ViewGroup.MarginLayoutParams) layoutParams).leftMargin + ((ViewGroup.MarginLayoutParams) layoutParams).rightMargin;
            measuredHeight = view.getMeasuredWidth();
        }
        float d2 = d() + f;
        float max = Math.max(c() + f, d2);
        float f2 = c;
        float min = Math.min(measuredHeight + f, f2);
        float a = gj1.a((measuredHeight / 3.0f) + f, d2 + f, max + f);
        float f3 = (min + a) / 2.0f;
        int[] iArr = d;
        float f4 = 2.0f * d2;
        if (f2 <= f4) {
            iArr = new int[]{0};
        }
        int[] iArr2 = e;
        if (vjVar.f() == 1) {
            iArr = c.a(iArr);
            iArr2 = c.a(iArr2);
        }
        int[] iArr3 = iArr2;
        int[] iArr4 = iArr;
        float f5 = f;
        int max2 = (int) Math.max(1.0d, Math.floor(((f2 - (d.i(iArr3) * f3)) - (d.i(iArr4) * max)) / min));
        int ceil = (int) Math.ceil(f2 / min);
        int i = (ceil - max2) + 1;
        int[] iArr5 = new int[i];
        for (int i2 = 0; i2 < i; i2++) {
            iArr5[i2] = ceil - i2;
        }
        a c2 = a.c(f2, a, d2, max, iArr4, f3, iArr3, min, iArr5);
        this.c = c2.e();
        boolean i3 = i(c2, vjVar.a());
        int i4 = c2.d;
        if (i4 == 0 && c2.c == 0 && f2 > f4) {
            c2.c = 1;
            z = true;
        } else {
            z = i3;
        }
        if (z) {
            c2 = a.c(f2, a, d2, max, new int[]{c2.c}, f3, new int[]{i4}, min, new int[]{c2.g});
        }
        return d.d(view.getContext(), f5, c, c2, vjVar.f());
    }

    @Override // com.google.android.material.carousel.c
    public boolean h(vj vjVar, int i) {
        if (i >= this.c || vjVar.a() < this.c) {
            return i >= this.c && vjVar.a() < this.c;
        }
        return true;
    }

    boolean i(a aVar, int i) {
        int e2 = aVar.e() - i;
        boolean z = e2 > 0 && (aVar.c > 0 || aVar.d > 1);
        while (e2 > 0) {
            int i2 = aVar.c;
            if (i2 > 0) {
                aVar.c = i2 - 1;
            } else {
                int i3 = aVar.d;
                if (i3 > 1) {
                    aVar.d = i3 - 1;
                }
            }
            e2--;
        }
        return z;
    }
}
