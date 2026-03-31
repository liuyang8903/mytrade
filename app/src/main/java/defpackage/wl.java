package defpackage;

import android.R;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.TextView;
import java.util.ArrayList;
import java.util.List;
import net.metaquotes.metatrader4.terminal.a;
import net.metaquotes.metatrader4.types.SelectedRecord;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public class wl extends BaseAdapter {
    protected final Context m;
    private List n = new ArrayList();
    private boolean o = true;

    public wl(Context context) {
        this.m = context;
    }

    public void a() {
        t13.a();
        this.n.clear();
        a r0 = a.r0();
        if (r0 == null) {
            notifyDataSetChanged();
        } else {
            r0.selectedGet(this.n);
            notifyDataSetChanged();
        }
    }

    @Override // android.widget.Adapter
    public int getCount() {
        return this.n.size();
    }

    @Override // android.widget.BaseAdapter, android.widget.SpinnerAdapter
    public View getDropDownView(int i, View view, ViewGroup viewGroup) {
        if (view == null) {
            view = ((LayoutInflater) this.m.getSystemService("layout_inflater")).inflate(R.layout.simple_spinner_dropdown_item, viewGroup, false);
        }
        TextView textView = (TextView) view.findViewById(R.id.text1);
        if (textView != null) {
            textView.setText(((SelectedRecord) this.n.get(i)).b);
        }
        return view;
    }

    @Override // android.widget.Adapter
    public Object getItem(int i) {
        if (i >= this.n.size()) {
            return null;
        }
        return this.n.get(i);
    }

    @Override // android.widget.Adapter
    public long getItemId(int i) {
        if (i >= this.n.size()) {
            return -1L;
        }
        return ((SelectedRecord) this.n.get(i)).a;
    }

    @Override // android.widget.Adapter
    public View getView(int i, View view, ViewGroup viewGroup) {
        if (view == null) {
            view = ((LayoutInflater) this.m.getSystemService("layout_inflater")).inflate(net.metaquotes.metatrader4.R.layout.record_text, viewGroup, false);
        }
        SelectedRecord selectedRecord = (SelectedRecord) getItem(i);
        TextView textView = (TextView) view.findViewById(net.metaquotes.metatrader4.R.id.content);
        if (textView != null) {
            textView.setText(selectedRecord.b);
        }
        return view;
    }
}
