package net.metaquotes.metatrader4.ui.symbols;

import android.content.Context;
import android.text.Spannable;
import android.text.style.ForegroundColorSpan;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseExpandableListAdapter;
import android.widget.TextView;
import defpackage.rk2;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import net.metaquotes.metatrader4.R;
import net.metaquotes.metatrader4.tools.ExceptionHandler;
import net.metaquotes.metatrader4.types.SymbolRecord;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public class d extends BaseExpandableListAdapter {
    private List a = new ArrayList();
    private Context b;
    private int c;
    private int d;

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    static /* synthetic */ class a {
        static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[SymbolRecord.a.values().length];
            a = iArr;
            try {
                iArr[SymbolRecord.a.BY_NAME.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                a[SymbolRecord.a.BY_DESCRIPTION.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }

    d(Context context) {
        this.b = context;
        this.c = context.getResources().getColor(R.color.text_search_overlap_color);
    }

    private Spannable b(String str, int i, int i2) {
        Spannable newSpannable = Spannable.Factory.getInstance().newSpannable(str);
        try {
            newSpannable.setSpan(new ForegroundColorSpan(this.c), i, i + i2, 33);
            return newSpannable;
        } catch (Exception e) {
            ExceptionHandler.c(Thread.currentThread(), new IllegalArgumentException(String.format(Locale.getDefault(), "Can't highlight matched substring: text=[%s], start=[%d], length=[%d]", str, Integer.valueOf(i), Integer.valueOf(i2)), e));
            return newSpannable;
        }
    }

    public rk2 a(int i) {
        return (rk2) this.a.get(i);
    }

    public void c(List list, CharSequence charSequence) {
        if (list == null) {
            list = new ArrayList();
        }
        this.a = list;
        this.d = charSequence == null ? 0 : charSequence.length();
    }

    @Override // android.widget.ExpandableListAdapter
    public Object getChild(int i, int i2) {
        return ((rk2) this.a.get(i)).c.get(i2);
    }

    @Override // android.widget.ExpandableListAdapter
    public long getChildId(int i, int i2) {
        return i2;
    }

    @Override // android.widget.ExpandableListAdapter
    public View getChildView(int i, int i2, boolean z, View view, ViewGroup viewGroup) {
        if (view == null) {
            view = ((LayoutInflater) this.b.getSystemService("layout_inflater")).inflate(R.layout.record_symbol, (ViewGroup) null);
        }
        SymbolRecord symbolRecord = (SymbolRecord) ((rk2) this.a.get(i)).c.get(i2);
        TextView textView = (TextView) view.findViewById(R.id.symbol_name);
        TextView textView2 = (TextView) view.findViewById(R.id.symbol_description);
        textView.setText(symbolRecord.b);
        textView2.setText(symbolRecord.c);
        if (this.d != 0) {
            int i3 = a.a[symbolRecord.h.ordinal()];
            if (i3 == 1) {
                textView.setText(b(symbolRecord.b, symbolRecord.f, this.d));
                return view;
            }
            if (i3 == 2) {
                textView2.setText(b(symbolRecord.c, symbolRecord.f, this.d));
                return view;
            }
        }
        return view;
    }

    @Override // android.widget.ExpandableListAdapter
    public int getChildrenCount(int i) {
        return ((rk2) this.a.get(i)).c.size();
    }

    @Override // android.widget.ExpandableListAdapter
    public Object getGroup(int i) {
        return this.a.get(i);
    }

    @Override // android.widget.ExpandableListAdapter
    public int getGroupCount() {
        return this.a.size();
    }

    @Override // android.widget.ExpandableListAdapter
    public long getGroupId(int i) {
        return i;
    }

    @Override // android.widget.ExpandableListAdapter
    public View getGroupView(int i, boolean z, View view, ViewGroup viewGroup) {
        if (view == null) {
            view = ((LayoutInflater) this.b.getSystemService("layout_inflater")).inflate(R.layout.record_symbol_group, (ViewGroup) null);
        }
        ((TextView) view.findViewById(R.id.group)).setText(((rk2) this.a.get(i)).b);
        return view;
    }

    @Override // android.widget.ExpandableListAdapter
    public boolean hasStableIds() {
        return true;
    }

    @Override // android.widget.ExpandableListAdapter
    public boolean isChildSelectable(int i, int i2) {
        return true;
    }
}
