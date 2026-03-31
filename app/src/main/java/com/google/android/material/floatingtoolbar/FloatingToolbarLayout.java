package com.google.android.material.floatingtoolbar;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.appcompat.widget.e0;
import defpackage.ab3;
import defpackage.bf3;
import defpackage.by1;
import defpackage.ej1;
import defpackage.jp2;
import defpackage.lb2;
import defpackage.m92;
import defpackage.n51;
import defpackage.tb2;
import defpackage.yi1;
import defpackage.z03;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public class FloatingToolbarLayout extends FrameLayout {
    private static final String v = "FloatingToolbarLayout";
    private static final int w = lb2.u;
    private boolean m;
    private boolean n;
    private boolean o;
    private boolean p;
    private Rect q;
    private int r;
    private int s;
    private int t;
    private int u;

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    class a implements by1 {
        a() {
        }

        @Override // defpackage.by1
        public bf3 a(View view, bf3 bf3Var) {
            if (!FloatingToolbarLayout.this.m && !FloatingToolbarLayout.this.o && !FloatingToolbarLayout.this.n && !FloatingToolbarLayout.this.p) {
                return bf3Var;
            }
            n51 f = bf3Var.f(bf3.p.e() | bf3.p.a() | bf3.p.b());
            FloatingToolbarLayout.this.r = f.d;
            FloatingToolbarLayout.this.s = f.b;
            FloatingToolbarLayout.this.u = f.c;
            FloatingToolbarLayout.this.t = f.a;
            FloatingToolbarLayout.this.j();
            return bf3Var;
        }
    }

    public FloatingToolbarLayout(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, m92.z);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void j() {
        ViewGroup.LayoutParams layoutParams = getLayoutParams();
        Rect rect = this.q;
        if (rect == null) {
            Log.w(v, "Unable to update margins because original view margins are not set");
            return;
        }
        int i = rect.left + (this.m ? this.t : 0);
        int i2 = rect.right + (this.o ? this.u : 0);
        int i3 = rect.top + (this.n ? this.s : 0);
        int i4 = rect.bottom + (this.p ? this.r : 0);
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
        if (marginLayoutParams.bottomMargin == i4 && marginLayoutParams.leftMargin == i && marginLayoutParams.rightMargin == i2 && marginLayoutParams.topMargin == i3) {
            return;
        }
        marginLayoutParams.bottomMargin = i4;
        marginLayoutParams.leftMargin = i;
        marginLayoutParams.rightMargin = i2;
        marginLayoutParams.topMargin = i3;
        requestLayout();
    }

    @Override // android.view.View
    public void setLayoutParams(ViewGroup.LayoutParams layoutParams) {
        super.setLayoutParams(layoutParams);
        if (!(layoutParams instanceof ViewGroup.MarginLayoutParams)) {
            this.q = null;
            return;
        }
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
        this.q = new Rect(marginLayoutParams.leftMargin, marginLayoutParams.topMargin, marginLayoutParams.rightMargin, marginLayoutParams.bottomMargin);
        j();
    }

    public FloatingToolbarLayout(Context context, AttributeSet attributeSet, int i) {
        this(context, attributeSet, i, w);
    }

    public FloatingToolbarLayout(Context context, AttributeSet attributeSet, int i, int i2) {
        super(ej1.d(context, attributeSet, i, i2), attributeSet, i);
        Context context2 = getContext();
        e0 j = z03.j(context2, attributeSet, tb2.F3, i, i2, new int[0]);
        int i3 = tb2.G3;
        if (j.s(i3)) {
            int b = j.b(i3, 0);
            yi1 yi1Var = new yi1(jp2.e(context2, attributeSet, i, i2).m());
            yi1Var.i0(ColorStateList.valueOf(b));
            setBackground(yi1Var);
        }
        this.m = j.a(tb2.I3, true);
        this.n = j.a(tb2.K3, false);
        this.o = j.a(tb2.J3, true);
        this.p = j.a(tb2.H3, true);
        ab3.t0(this, new a());
        j.x();
    }
}
