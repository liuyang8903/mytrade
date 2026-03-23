package defpackage;

import android.content.Context;
import android.content.res.Resources;
import android.view.LayoutInflater;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.TextView;
import java.util.ArrayList;
import java.util.List;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public class i90 extends BaseAdapter {
    private List m = new ArrayList();
    private LayoutInflater n;
    private Resources o;

    public i90(Context context) {
        if (context != null) {
            this.n = (LayoutInflater) context.getSystemService("layout_inflater");
            this.o = context.getResources();
        }
    }

    public void a(Menu menu, int i) {
        this.m.clear();
        while (i < menu.size()) {
            this.m.add(menu.getItem(i));
            i++;
        }
        notifyDataSetInvalidated();
    }

    @Override // android.widget.Adapter
    public int getCount() {
        return this.m.size();
    }

    @Override // android.widget.Adapter
    public Object getItem(int i) {
        try {
            return this.m.get(i);
        } catch (IndexOutOfBoundsException unused) {
            return null;
        }
    }

    @Override // android.widget.Adapter
    public long getItemId(int i) {
        return 0L;
    }

    @Override // android.widget.Adapter
    public View getView(int i, View view, ViewGroup viewGroup) {
        MenuItem menuItem = (MenuItem) getItem(i);
        if (view == null) {
            view = this.n.inflate(p12.Y, (ViewGroup) null);
        }
        TextView textView = (TextView) view.findViewById(c12.v0);
        if (menuItem != null && textView != null) {
            int i2 = menuItem.isEnabled() ? j02.b : j02.a;
            textView.setText(menuItem.getTitle());
            textView.setEnabled(menuItem.isEnabled());
            Resources resources = this.o;
            if (resources != null) {
                textView.setTextColor(resources.getColor(i2));
            }
        }
        return view;
    }
}
