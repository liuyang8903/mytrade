package com.google.android.material.bottomsheet;

import android.view.View;
import defpackage.m03;
import defpackage.p5;
import defpackage.z03;
import java.util.Iterator;
import java.util.List;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
class c extends m03.b {
    private final View c;
    private int d;
    private int e;
    private final int[] f;

    public c(View view) {
        super(0);
        this.f = new int[2];
        this.c = view;
    }

    @Override // m03.b
    public void b(m03 m03Var) {
        this.c.setTranslationY(0.0f);
    }

    @Override // m03.b
    public void c(m03 m03Var) {
        this.c.getLocationOnScreen(this.f);
        this.d = this.f[1];
    }

    @Override // m03.b
    public z03 d(z03 z03Var, List list) {
        Iterator it = list.iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            if ((((m03) it.next()).c() & z03.m.a()) != 0) {
                this.c.setTranslationY(p5.c(this.e, 0, r0.b()));
                break;
            }
        }
        return z03Var;
    }

    @Override // m03.b
    public m03.a e(m03 m03Var, m03.a aVar) {
        this.c.getLocationOnScreen(this.f);
        int i = this.d - this.f[1];
        this.e = i;
        this.c.setTranslationY(i);
        return aVar;
    }
}
