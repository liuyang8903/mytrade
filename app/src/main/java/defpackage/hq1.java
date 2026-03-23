package defpackage;

import android.view.View;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public final class hq1 implements View.OnClickListener {
    final a m;
    final int n;

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    public interface a {
        void c(int i, View view);
    }

    public hq1(a aVar, int i) {
        this.m = aVar;
        this.n = i;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        this.m.c(this.n, view);
    }
}
