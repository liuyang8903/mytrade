package androidx.appcompat.view.menu;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import androidx.appcompat.view.menu.k;
import java.util.ArrayList;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public class d extends BaseAdapter {
    e m;
    private int n = -1;
    private boolean o;
    private final boolean p;
    private final LayoutInflater q;
    private final int r;

    public d(e eVar, LayoutInflater layoutInflater, boolean z, int i) {
        this.p = z;
        this.q = layoutInflater;
        this.m = eVar;
        this.r = i;
        a();
    }

    void a() {
        g x = this.m.x();
        if (x != null) {
            ArrayList B = this.m.B();
            int size = B.size();
            for (int i = 0; i < size; i++) {
                if (((g) B.get(i)) == x) {
                    this.n = i;
                    return;
                }
            }
        }
        this.n = -1;
    }

    public e c() {
        return this.m;
    }

    @Override // android.widget.Adapter
    /* renamed from: d, reason: merged with bridge method [inline-methods] */
    public g getItem(int i) {
        ArrayList B = this.p ? this.m.B() : this.m.G();
        int i2 = this.n;
        if (i2 >= 0 && i >= i2) {
            i++;
        }
        return (g) B.get(i);
    }

    public void f(boolean z) {
        this.o = z;
    }

    @Override // android.widget.Adapter
    public int getCount() {
        return this.n < 0 ? (this.p ? this.m.B() : this.m.G()).size() : r0.size() - 1;
    }

    @Override // android.widget.Adapter
    public long getItemId(int i) {
        return i;
    }

    @Override // android.widget.Adapter
    public View getView(int i, View view, ViewGroup viewGroup) {
        if (view == null) {
            view = this.q.inflate(this.r, viewGroup, false);
        }
        int groupId = getItem(i).getGroupId();
        int i2 = i - 1;
        ListMenuItemView listMenuItemView = (ListMenuItemView) view;
        listMenuItemView.setGroupDividerEnabled(this.m.I() && groupId != (i2 >= 0 ? getItem(i2).getGroupId() : groupId));
        k.a aVar = (k.a) view;
        if (this.o) {
            listMenuItemView.setForceShowIcon(true);
        }
        aVar.d(getItem(i), 0);
        return view;
    }

    @Override // android.widget.BaseAdapter
    public void notifyDataSetChanged() {
        a();
        super.notifyDataSetChanged();
    }
}
