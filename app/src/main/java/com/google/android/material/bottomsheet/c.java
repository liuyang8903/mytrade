package com.google.android.material.bottomsheet;

import android.view.View;
import defpackage.bf3;
import defpackage.ne3;
import defpackage.q5;
import java.util.Iterator;
import java.util.List;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
class c extends ne3.b {
    private final View c;
    private int d;
    private int e;
    private final int[] f;

    public c(View view) {
        super(0);
        this.f = new int[2];
        this.c = view;
    }

    @Override // ne3.b
    public void b(ne3 ne3Var) {
        this.c.setTranslationY(0.0f);
    }

    @Override // ne3.b
    public void c(ne3 ne3Var) {
        this.c.getLocationOnScreen(this.f);
        this.d = this.f[1];
    }

    @Override // ne3.b
    public bf3 d(bf3 bf3Var, List list) {
        Iterator it = list.iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            if ((((ne3) it.next()).d() & bf3.p.b()) != 0) {
                this.c.setTranslationY(q5.c(this.e, 0, r0.c()));
                break;
            }
        }
        return bf3Var;
    }

    @Override // ne3.b
    public ne3.a e(ne3 ne3Var, ne3.a aVar) {
        this.c.getLocationOnScreen(this.f);
        int i = this.d - this.f[1];
        this.e = i;
        this.c.setTranslationY(i);
        return aVar;
    }
}
