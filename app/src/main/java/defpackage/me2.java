package defpackage;

import android.content.Context;
import android.database.Cursor;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public abstract class me2 extends pa0 {
    private int u;
    private int v;
    private LayoutInflater w;

    public me2(Context context, int i, Cursor cursor, boolean z) {
        super(context, cursor, z);
        this.v = i;
        this.u = i;
        this.w = (LayoutInflater) context.getSystemService("layout_inflater");
    }

    @Override // defpackage.pa0
    public View h(Context context, Cursor cursor, ViewGroup viewGroup) {
        return this.w.inflate(this.v, viewGroup, false);
    }

    @Override // defpackage.pa0
    public View i(Context context, Cursor cursor, ViewGroup viewGroup) {
        return this.w.inflate(this.u, viewGroup, false);
    }
}
