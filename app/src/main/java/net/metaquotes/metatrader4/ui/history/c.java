package net.metaquotes.metatrader4.ui.history;

import android.content.Context;
import android.content.res.Resources;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.TextView;
import defpackage.jr2;
import defpackage.kp2;
import defpackage.nw0;
import defpackage.of1;
import defpackage.yn2;
import java.lang.ref.WeakReference;
import net.metaquotes.metatrader4.R;
import net.metaquotes.metatrader4.types.HistoryInfoRecord;
import net.metaquotes.metatrader4.ui.trade.widgets.TradeTableRowView;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public class c extends BaseAdapter implements TradeTableRowView.b {
    private static final int[] s = {1, 2, 3, 4, 5, 6, 7, 8, 9, 10, 11, 12};
    private final Context m;
    private int o;
    private final WeakReference r;
    private final Object n = new Object();
    private HistoryInfoRecord p = new HistoryInfoRecord();
    private int q = 0;

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    class a extends jr2.b {
        final /* synthetic */ Resources c;

        a(Resources resources) {
            this.c = resources;
        }

        @Override // net.metaquotes.metatrader4.ui.trade.widgets.TradeTableRowView.a
        public String d(int i) {
            Resources resources = this.c;
            if (resources == null || i < 0) {
                return "";
            }
            int[] iArr = this.a;
            return i < iArr.length ? resources.getString(iArr[i]) : "";
        }
    }

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    class b implements TradeTableRowView.b {
        final /* synthetic */ c m;
        final /* synthetic */ TradeTableRowView n;

        b(c cVar, TradeTableRowView tradeTableRowView) {
            this.m = cVar;
            this.n = tradeTableRowView;
        }

        @Override // net.metaquotes.metatrader4.ui.trade.widgets.TradeTableRowView.b
        public boolean a(View view, int i, int i2, int i3) {
            return this.m.a(view, i, i2, i3);
        }

        @Override // net.metaquotes.metatrader4.ui.trade.widgets.TradeTableRowView.b
        public boolean c(View view, int i) {
            boolean z = false;
            if (!this.m.c(view, i)) {
                return false;
            }
            net.metaquotes.metatrader4.terminal.a r0 = net.metaquotes.metatrader4.terminal.a.r0();
            if (r0 != null && r0.tradeHistorySortDirection()) {
                z = true;
            }
            this.n.f(i, z);
            return true;
        }
    }

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    /* renamed from: net.metaquotes.metatrader4.ui.history.c$c, reason: collision with other inner class name */
    public interface InterfaceC0161c {
        void v(int i, boolean z);
    }

    public c(Context context, InterfaceC0161c interfaceC0161c) {
        net.metaquotes.metatrader4.terminal.a r0 = net.metaquotes.metatrader4.terminal.a.r0();
        this.m = context;
        this.r = new WeakReference(interfaceC0161c);
        if (r0 != null) {
            this.o = r0.tradeHistoryTotal();
        } else {
            this.o = 0;
        }
    }

    private View d(View view, ViewGroup viewGroup) {
        Context context = this.m;
        if (context == null) {
            return null;
        }
        if (view == null) {
            view = ((LayoutInflater) context.getSystemService("layout_inflater")).inflate(R.layout.record_history_deals_summary, viewGroup, false);
        }
        ((HistoryInfoViewWide) view.findViewById(R.id.info)).setInfo(this.p);
        TextView textView = (TextView) view.findViewById(R.id.profit);
        HistoryInfoRecord historyInfoRecord = this.p;
        textView.setText(yn2.i(historyInfoRecord.e, historyInfoRecord.f));
        Resources resources = this.m.getResources();
        if (this.p.a < 0.0d) {
            textView.setTextColor(resources.getColor(R.color.color_direction_down));
            return view;
        }
        textView.setTextColor(resources.getColor(R.color.color_direction_up));
        return view;
    }

    private View h(TradeTableRowView tradeTableRowView) {
        tradeTableRowView.setAdapter(new a(this.m.getResources()));
        tradeTableRowView.setOnClickListener(new b(this, tradeTableRowView));
        net.metaquotes.metatrader4.terminal.a r0 = net.metaquotes.metatrader4.terminal.a.r0();
        int tradeHistorySortMode = r0 == null ? -1 : r0.tradeHistorySortMode();
        int i = 0;
        boolean z = r0 != null && r0.tradeHistorySortDirection();
        while (true) {
            int[] iArr = s;
            if (i >= iArr.length) {
                return tradeTableRowView;
            }
            if (iArr[i] == tradeHistorySortMode) {
                tradeTableRowView.f(i, z);
                return tradeTableRowView;
            }
            i++;
        }
    }

    @Override // net.metaquotes.metatrader4.ui.trade.widgets.TradeTableRowView.b
    public boolean a(View view, int i, int i2, int i3) {
        this.q = i2;
        return view != null && view.getTag() == null;
    }

    @Override // net.metaquotes.metatrader4.ui.trade.widgets.TradeTableRowView.b
    public boolean c(View view, int i) {
        InterfaceC0161c interfaceC0161c;
        net.metaquotes.metatrader4.terminal.a r0 = net.metaquotes.metatrader4.terminal.a.r0();
        if (r0 == null) {
            return false;
        }
        int tradeHistorySortMode = r0.tradeHistorySortMode();
        boolean tradeHistorySortDirection = r0.tradeHistorySortDirection();
        if (i >= 0) {
            int[] iArr = s;
            if (i < iArr.length) {
                int i2 = iArr[i];
                r0.tradeHistorySort(i2, (tradeHistorySortMode == i2) ^ tradeHistorySortDirection);
                WeakReference weakReference = this.r;
                if (weakReference != null && (interfaceC0161c = (InterfaceC0161c) weakReference.get()) != null) {
                    interfaceC0161c.v(i2, (tradeHistorySortMode == i2) ^ tradeHistorySortDirection);
                }
                return true;
            }
        }
        return false;
    }

    public TradeTableRowView f() {
        TradeTableRowView tradeTableRowView = new TradeTableRowView(this.m);
        h(tradeTableRowView);
        return tradeTableRowView;
    }

    public int g() {
        return this.q;
    }

    @Override // android.widget.Adapter
    public int getCount() {
        int i;
        synchronized (this.n) {
            try {
                i = of1.j() ? this.o + 1 : this.o;
            } catch (Throwable th) {
                throw th;
            }
        }
        return i;
    }

    @Override // android.widget.Adapter
    public Object getItem(int i) {
        net.metaquotes.metatrader4.terminal.a r0 = net.metaquotes.metatrader4.terminal.a.r0();
        if (r0 == null) {
            return null;
        }
        return r0.tradeHistoryGet(i);
    }

    @Override // android.widget.Adapter
    public long getItemId(int i) {
        return 0L;
    }

    @Override // android.widget.BaseAdapter, android.widget.Adapter
    public int getItemViewType(int i) {
        if (!of1.j()) {
            return 0;
        }
        synchronized (this.n) {
            try {
                return i == this.o ? 1 : 0;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // android.widget.Adapter
    public View getView(int i, View view, ViewGroup viewGroup) {
        View view2 = view;
        if (getItemViewType(i) != 0) {
            return d(view, viewGroup);
        }
        if (view == null) {
            if (of1.j()) {
                jr2 jr2Var = new jr2(this.m);
                jr2Var.setOnClickListener(this);
                jr2Var.v();
                view2 = jr2Var;
            } else {
                view2 = new nw0(this.m);
            }
        }
        view2.setTag(getItem(i));
        return view2;
    }

    @Override // android.widget.BaseAdapter, android.widget.Adapter
    public int getViewTypeCount() {
        return 2;
    }

    public boolean i() {
        kp2.a();
        net.metaquotes.metatrader4.terminal.a r0 = net.metaquotes.metatrader4.terminal.a.r0();
        if (r0 != null && of1.j()) {
            r0.tradeHistoryInfo(this.p);
        }
        synchronized (this.n) {
            boolean z = false;
            try {
                if (r0 == null) {
                    this.o = 0;
                    notifyDataSetChanged();
                    return false;
                }
                boolean accountsIsBasesVisible = r0.accountsIsBasesVisible();
                int tradeHistoryTotal = r0.tradeHistoryTotal();
                this.o = tradeHistoryTotal;
                if (tradeHistoryTotal < 0) {
                    this.o = 0;
                } else {
                    z = accountsIsBasesVisible;
                }
                notifyDataSetChanged();
                return z;
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
