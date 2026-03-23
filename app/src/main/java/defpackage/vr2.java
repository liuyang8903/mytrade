package defpackage;

import android.view.View;
import defpackage.m03;
import java.util.List;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public class vr2 extends m03.b {
    private View c;
    private int d;
    private int e;
    private float f;

    public vr2(View view, int i, int i2, int i3) {
        this(view, i, i2, i3, 1.0f);
    }

    @Override // m03.b
    public void b(m03 m03Var) {
        this.c.setTranslationX(0.0f);
        this.c.setTranslationY(0.0f);
    }

    @Override // m03.b
    public z03 d(z03 z03Var, List list) {
        c11 a = c11.a(c11.d(z03Var.f(this.e), z03Var.f(this.d)), c11.e);
        this.c.setTranslationX((a.a - a.c) * this.f);
        this.c.setTranslationY((a.b - a.d) * this.f);
        return z03Var;
    }

    public vr2(View view, int i, int i2, int i3, float f) {
        super(i3);
        this.c = view;
        this.d = i;
        this.e = i2;
        this.f = f;
    }
}
