package defpackage;

import android.content.Context;
import android.database.Cursor;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public abstract class s42 extends b90 {
    private int u;
    private int v;
    private LayoutInflater w;

    public s42(Context context, int i, Cursor cursor, boolean z) {
        super(context, cursor, z);
        this.v = i;
        this.u = i;
        this.w = (LayoutInflater) context.getSystemService("layout_inflater");
    }

    @Override // defpackage.b90
    public View h(Context context, Cursor cursor, ViewGroup viewGroup) {
        return this.w.inflate(this.v, viewGroup, false);
    }

    @Override // defpackage.b90
    public View i(Context context, Cursor cursor, ViewGroup viewGroup) {
        return this.w.inflate(this.u, viewGroup, false);
    }
}
