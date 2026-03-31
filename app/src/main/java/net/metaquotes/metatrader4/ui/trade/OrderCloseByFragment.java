package net.metaquotes.metatrader4.ui.trade;

import android.content.Context;
import android.content.res.Resources;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AdapterView;
import android.widget.BaseAdapter;
import android.widget.Button;
import android.widget.SpinnerAdapter;
import android.widget.TextView;
import defpackage.c03;
import defpackage.d82;
import defpackage.t13;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import net.metaquotes.common.ui.MetaTraderSpinner;
import net.metaquotes.metatrader4.R;
import net.metaquotes.metatrader4.types.TradeRecord;
import net.metaquotes.metatrader4.types.TradeTransaction;
import net.metaquotes.metatrader4.ui.trade.CloseByList;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public class OrderCloseByFragment extends net.metaquotes.metatrader4.ui.trade.a implements AdapterView.OnItemSelectedListener, View.OnClickListener, CloseByList.c {
    private d O0;
    private CloseByList P0;
    private final d82 Q0;

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    class a implements d82 {
        a() {
        }

        @Override // defpackage.d82
        public void a(int i, int i2, Object obj) {
            View findViewById;
            View s0 = OrderCloseByFragment.this.s0();
            if (s0 == null || OrderCloseByFragment.this.O0 == null || (findViewById = s0.findViewById(R.id.trades)) == null) {
                return;
            }
            if (i == 0) {
                OrderCloseByFragment.this.O0.g();
            } else if (OrderCloseByFragment.this.O0.d()) {
                findViewById.invalidate();
            }
        }
    }

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    private static class b {
        public final int a;
        public final String b;

        public String toString() {
            return this.b;
        }

        private b(int i, String str) {
            this.b = str;
            this.a = i;
        }
    }

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    private static class c extends BaseAdapter {
        private final Context m;
        private final ArrayList n = new ArrayList();

        public c(Context context) {
            this.m = context;
        }

        public void a(b bVar) {
            this.n.add(bVar);
        }

        @Override // android.widget.Adapter
        public int getCount() {
            return this.n.size();
        }

        @Override // android.widget.BaseAdapter, android.widget.SpinnerAdapter
        public View getDropDownView(int i, View view, ViewGroup viewGroup) {
            if (view == null) {
                view = ((LayoutInflater) this.m.getSystemService("layout_inflater")).inflate(R.layout.record_param_spinner_dropdown, viewGroup, false);
            }
            TextView textView = (TextView) view.findViewById(R.id.param_title);
            if (textView != null) {
                textView.setText(((b) getItem(i)).b);
                textView.setGravity(17);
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
                view = ((LayoutInflater) this.m.getSystemService("layout_inflater")).inflate(R.layout.record_param_spinner, viewGroup, false);
            }
            TextView textView = (TextView) view.findViewById(R.id.param_title);
            if (textView != null) {
                textView.setText(((b) getItem(i)).b);
                textView.setGravity(17);
            }
            return view;
        }
    }

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    private class d extends BaseAdapter {
        private final Context m;
        private final String n;
        private final int o;
        private final List p;
        private int q;
        private final int r;

        public int a() {
            return this.r;
        }

        public int c() {
            return this.q;
        }

        public boolean d() {
            net.metaquotes.metatrader4.terminal.a r0 = net.metaquotes.metatrader4.terminal.a.r0();
            boolean z = false;
            if (r0 == null) {
                return false;
            }
            Iterator it = this.p.iterator();
            while (it.hasNext()) {
                if (r0.tradeUpdate((TradeRecord) it.next())) {
                    z = true;
                }
            }
            return z;
        }

        public void f(int i) {
            this.q = i;
            g();
        }

        public boolean g() {
            t13.a();
            ArrayList arrayList = new ArrayList();
            net.metaquotes.metatrader4.terminal.a r0 = net.metaquotes.metatrader4.terminal.a.r0();
            this.p.clear();
            int i = 0;
            if (r0 == null || !r0.tradeGet(arrayList)) {
                return false;
            }
            int size = arrayList.size();
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                TradeRecord tradeRecord = (TradeRecord) obj;
                if (tradeRecord.e <= 1 && tradeRecord.a.equals(this.n) && (this.q != 73 || tradeRecord.e != this.o)) {
                    this.p.add(tradeRecord);
                }
            }
            notifyDataSetChanged();
            return true;
        }

        @Override // android.widget.Adapter
        public int getCount() {
            return this.p.size();
        }

        @Override // android.widget.Adapter
        public Object getItem(int i) {
            return this.p.get(i);
        }

        @Override // android.widget.Adapter
        public long getItemId(int i) {
            return ((TradeRecord) getItem(i)).c;
        }

        @Override // android.widget.Adapter
        public View getView(int i, View view, ViewGroup viewGroup) {
            TradeRecord tradeRecord = (TradeRecord) getItem(i);
            if (view == null) {
                view = new CloseByRecordView(this.m);
            }
            view.setTag(tradeRecord);
            return view;
        }

        private d(Context context, TradeTransaction tradeTransaction) {
            this.p = new ArrayList();
            this.q = 73;
            this.m = context;
            if (tradeTransaction != null) {
                this.n = tradeTransaction.o;
                this.o = tradeTransaction.s;
                this.r = tradeTransaction.m;
            } else {
                this.n = "";
                this.o = 0;
                this.r = 0;
            }
        }
    }

    public OrderCloseByFragment() {
        super(true);
        this.Q0 = new a();
    }

    @Override // androidx.fragment.app.Fragment
    public View S0(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        return layoutInflater.inflate(R.layout.fragment_order_close_by, viewGroup, false);
    }

    @Override // net.metaquotes.metatrader4.ui.trade.a, androidx.fragment.app.Fragment
    public void e1() {
        super.e1();
        net.metaquotes.metatrader4.terminal.a r0 = net.metaquotes.metatrader4.terminal.a.r0();
        if (r0 != null) {
            r0.f((short) 1000, this.Q0);
        }
    }

    @Override // net.metaquotes.metatrader4.ui.trade.a, androidx.fragment.app.Fragment
    public void j1() {
        super.j1();
        net.metaquotes.metatrader4.terminal.a r0 = net.metaquotes.metatrader4.terminal.a.r0();
        if (r0 != null) {
            r0.e((short) 1000, this.Q0);
        }
    }

    @Override // defpackage.oc, androidx.fragment.app.Fragment
    public void l1() {
        String str;
        super.l1();
        D2();
        Resources i0 = i0();
        if (i0 != null && this.J0 != null) {
            B2(i0.getString(R.string.close_order) + " #" + this.J0.m);
        }
        TradeTransaction tradeTransaction = this.J0;
        if (tradeTransaction == null || (str = tradeTransaction.o) == null) {
            this.N0.g(this);
            return;
        }
        StringBuilder sb = new StringBuilder(str);
        sb.append(", ");
        sb.append(TradeRecord.c(this.J0.s));
        sb.append(" ");
        c03.u(sb, this.J0.q, true);
        sb.append(" at ");
        TradeTransaction tradeTransaction2 = this.J0;
        c03.o(sb, tradeTransaction2.v, tradeTransaction2.p, 0);
        z2(sb.toString());
    }

    @Override // net.metaquotes.metatrader4.ui.trade.a, defpackage.oc, androidx.fragment.app.Fragment
    public void n1(View view, Bundle bundle) {
        super.n1(view, bundle);
        if (this.J0 == null || this.K0 == null) {
            return;
        }
        d dVar = new d(H(), this.J0);
        this.O0 = dVar;
        dVar.g();
        CloseByList closeByList = (CloseByList) view.findViewById(R.id.trades);
        this.P0 = closeByList;
        if (closeByList != null) {
            closeByList.setTopDivider(view.findViewById(R.id.top_divider));
            this.P0.setAdapter(this.O0);
            this.P0.setChoiceMode(1);
            this.P0.setOnOrderSelectedListener(this);
            if (this.O0.getCount() > 0) {
                this.P0.setSelectedOrder(((TradeRecord) this.O0.getItem(0)).c);
            }
        }
        net.metaquotes.metatrader4.terminal.a r0 = net.metaquotes.metatrader4.terminal.a.r0();
        c cVar = new c(H());
        cVar.a(new b(73, o0(R.string.position_close_by)));
        if (r0 == null || r0.tradeIsMultiCloseByEnabled(this.O0.a())) {
            cVar.a(new b(74, o0(R.string.position_multiple_close_by)));
        }
        MetaTraderSpinner metaTraderSpinner = (MetaTraderSpinner) view.findViewById(R.id.close_by_type);
        if (metaTraderSpinner != null) {
            metaTraderSpinner.setAdapter((SpinnerAdapter) cVar);
            metaTraderSpinner.setOnItemSelectedListener(this);
        }
        View findViewById = view.findViewById(R.id.button_close);
        if (findViewById != null) {
            findViewById.setOnClickListener(this);
        }
        N2(this.K0);
        if (r0 != null) {
            L2(r0.selectedGetTradable(this.K0.a));
        }
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        CloseByList closeByList;
        TradeTransaction tradeTransaction = this.J0;
        if (tradeTransaction == null) {
            return;
        }
        tradeTransaction.r = this.O0.c();
        TradeTransaction tradeTransaction2 = this.J0;
        if (tradeTransaction2.r != 73) {
            tradeTransaction2.n = 0;
        } else if (s0() == null || (closeByList = this.P0) == null) {
            return;
        } else {
            this.J0.n = closeByList.getSelectedOrder();
        }
        K2();
    }

    @Override // android.widget.AdapterView.OnItemSelectedListener
    public void onItemSelected(AdapterView adapterView, View view, int i, long j) {
        if (s0() == null) {
            return;
        }
        if (i == 0) {
            this.O0.f(73);
            CloseByList closeByList = this.P0;
            if (closeByList != null) {
                closeByList.setChoiceMode(1);
            }
        } else if (i == 1) {
            this.O0.f(74);
            CloseByList closeByList2 = this.P0;
            if (closeByList2 != null) {
                closeByList2.setChoiceMode(0);
            }
        }
        CloseByList closeByList3 = this.P0;
        if (closeByList3 != null) {
            p(closeByList3.getSelectedOrder());
        }
    }

    @Override // net.metaquotes.metatrader4.ui.trade.CloseByList.c
    public void p(int i) {
        Button button;
        View s0 = s0();
        if (s0 == null || (button = (Button) s0.findViewById(R.id.button_close)) == null) {
            return;
        }
        d dVar = this.O0;
        if (dVar == null || dVar.c() != 73) {
            button.setText("CLOSE");
            return;
        }
        button.setEnabled(i > 0);
        if (i == 0) {
            button.setText("CLOSE");
            return;
        }
        button.setText("CLOSE by #" + i);
    }

    @Override // android.widget.AdapterView.OnItemSelectedListener
    public void onNothingSelected(AdapterView adapterView) {
    }
}
