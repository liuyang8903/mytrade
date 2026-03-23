package defpackage;

import android.R;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.TextView;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.List;
import net.metaquotes.metatrader4.terminal.a;
import net.metaquotes.metatrader4.types.TradeSymbol;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public class kr2 extends BaseAdapter {
    private final WeakReference m;
    private final List n = new ArrayList();

    public kr2(Context context) {
        this.m = new WeakReference((LayoutInflater) context.getSystemService("layout_inflater"));
    }

    public void a() {
        kp2.a();
        this.n.clear();
        a r0 = a.r0();
        if (r0 != null) {
            r0.selectedGetTradable(this.n);
        }
        notifyDataSetChanged();
    }

    @Override // android.widget.Adapter
    public int getCount() {
        return this.n.size();
    }

    @Override // android.widget.BaseAdapter, android.widget.SpinnerAdapter
    public View getDropDownView(int i, View view, ViewGroup viewGroup) {
        if (view == null) {
            view = ((LayoutInflater) this.m.get()).inflate(R.layout.simple_spinner_dropdown_item, viewGroup, false);
        }
        TradeSymbol tradeSymbol = (TradeSymbol) getItem(i);
        TextView textView = (TextView) view.findViewById(R.id.text1);
        if (textView != null) {
            textView.setText(tradeSymbol.b);
        }
        return view;
    }

    @Override // android.widget.Adapter
    public Object getItem(int i) {
        return this.n.get(i);
    }

    @Override // android.widget.Adapter
    public long getItemId(int i) {
        return i;
    }

    @Override // android.widget.Adapter
    public View getView(int i, View view, ViewGroup viewGroup) {
        if (view == null) {
            view = ((LayoutInflater) this.m.get()).inflate(net.metaquotes.metatrader4.R.layout.record_text, viewGroup, false);
        }
        TradeSymbol tradeSymbol = (TradeSymbol) getItem(i);
        TextView textView = (TextView) view.findViewById(net.metaquotes.metatrader4.R.id.content);
        if (textView != null) {
            textView.setText(tradeSymbol.b);
        }
        return view;
    }
}
