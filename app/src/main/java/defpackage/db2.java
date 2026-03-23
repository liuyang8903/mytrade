package defpackage;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import net.metaquotes.metatrader4.terminal.a;
import net.metaquotes.metatrader4.types.SelectedRecord;
import net.metaquotes.metatrader4.ui.selected.SelectedExtView;
import net.metaquotes.metatrader4.ui.selected.SelectedView;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public class db2 extends BaseAdapter {
    private List m = new ArrayList();
    private final Context n;
    private final int o;

    public db2(Context context, int i) {
        this.n = context;
        this.o = i;
    }

    public void a(db2 db2Var) {
        kp2.a();
        this.m.clear();
        for (int i = 0; i < db2Var.getCount(); i++) {
            this.m.add((SelectedRecord) db2Var.getItem(i));
        }
        notifyDataSetChanged();
    }

    public void c(List list) {
        kp2.a();
        this.m.clear();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            this.m.add((SelectedRecord) it.next());
        }
        notifyDataSetChanged();
    }

    public void d() {
        kp2.a();
        this.m.clear();
        notifyDataSetChanged();
    }

    public Context f() {
        return this.n;
    }

    public int g() {
        return this.o;
    }

    @Override // android.widget.Adapter
    public int getCount() {
        kp2.a();
        return this.m.size();
    }

    @Override // android.widget.Adapter
    public Object getItem(int i) {
        if (i < 0 || i >= this.m.size()) {
            return null;
        }
        return this.m.get(i);
    }

    @Override // android.widget.Adapter
    public long getItemId(int i) {
        if (i < 0 || i >= this.m.size()) {
            return 0L;
        }
        return ((SelectedRecord) this.m.get(i)).a;
    }

    @Override // android.widget.Adapter
    public View getView(int i, View view, ViewGroup viewGroup) {
        if (view == null) {
            view = this.o == 0 ? new SelectedView(f()) : new SelectedExtView(f());
        }
        view.setTag(getItem(i));
        return view;
    }

    public boolean h() {
        a r0 = a.r0();
        boolean z = false;
        if (r0 == null) {
            return false;
        }
        for (SelectedRecord selectedRecord : this.m) {
            if (r0.selectedUpdate(selectedRecord.a, selectedRecord)) {
                z = true;
            }
        }
        return z;
    }
}
