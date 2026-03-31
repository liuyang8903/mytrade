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

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public class va0 extends BaseAdapter {
    private List m = new ArrayList();
    private LayoutInflater n;
    private Resources o;

    public va0(Context context) {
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
            view = this.n.inflate(za2.X, (ViewGroup) null);
        }
        TextView textView = (TextView) view.findViewById(ma2.s0);
        if (menuItem != null && textView != null) {
            int i2 = menuItem.isEnabled() ? t92.b : t92.a;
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
