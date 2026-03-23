package defpackage;

import android.content.Context;
import android.content.res.Resources;
import net.metaquotes.metatrader4.R;
import net.metaquotes.metatrader4.types.TradeRecord;
import net.metaquotes.metatrader4.ui.trade.widgets.TradeTableRowView;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public class jr2 extends TradeTableRowView {
    private static int E = 0;
    private static int F = 0;
    private static int G = 0;
    private static int H = 0;
    private static int I = 0;
    private static int J = -16777216;
    private static int K = -16777216;
    public boolean D;

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    class a extends b {
        a() {
        }

        @Override // net.metaquotes.metatrader4.ui.trade.widgets.TradeTableRowView.a
        public int b() {
            Object tag = jr2.this.getTag();
            if (!(tag instanceof TradeRecord)) {
                return super.b();
            }
            TradeRecord tradeRecord = (TradeRecord) tag;
            byte b = tradeRecord.b;
            double d = (b == 5 || b == 3) ? 100.0d : 10.0d;
            double a = cr2.a(tradeRecord);
            double b2 = cr2.b(tradeRecord);
            if (a <= 0.0d && b2 <= 0.0d) {
                return 0;
            }
            if (a <= d && b2 <= d) {
                return a < b2 ? jr2.G : jr2.H;
            }
            if (a <= d) {
                return jr2.G;
            }
            if (b2 <= d) {
                return jr2.H;
            }
            return 0;
        }

        @Override // net.metaquotes.metatrader4.ui.trade.widgets.TradeTableRowView.a
        public String d(int i) {
            return (((TradeTableRowView) jr2.this).A == null || i < 0 || i >= ((TradeTableRowView) jr2.this).A.length || ((TradeTableRowView) jr2.this).A[i] == null) ? "" : ((TradeTableRowView) jr2.this).A[i];
        }

        @Override // net.metaquotes.metatrader4.ui.trade.widgets.TradeTableRowView.a
        public int e(int i) {
            if (i == 2) {
                Object tag = jr2.this.getTag();
                if (tag instanceof TradeRecord) {
                    int i2 = ((TradeRecord) tag).e;
                    return (i2 == 0 || i2 == 2 || i2 == 4) ? jr2.E : (i2 == 1 || i2 == 3 || i2 == 5) ? jr2.F : jr2.I;
                }
            }
            return TradeTableRowView.B.equals(d(i)) ? jr2.K : jr2.J;
        }

        @Override // jr2.b, net.metaquotes.metatrader4.ui.trade.widgets.TradeTableRowView.a
        public float g(int i) {
            if (i != 8 || jr2.this.D) {
                return b.b[i];
            }
            return 0.0f;
        }
    }

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    public static abstract class b extends TradeTableRowView.a {
        protected static final float[] b = {1.0f, 1.5f, 1.0f, 1.0f, 1.0f, 1.0f, 1.0f, 1.0f, 1.5f, 1.0f, 1.0f, 1.0f};
        protected final int[] a = {R.string.order, R.string.time_trade, R.string.type, R.string.volume_trade, R.string.symbol, R.string.price_trade, R.string.sl_trade, R.string.tp_trade, R.string.time_trade, R.string.price_trade, R.string.swap_trade, R.string.profit_trade};

        @Override // net.metaquotes.metatrader4.ui.trade.widgets.TradeTableRowView.a
        public int a() {
            return b.length;
        }

        @Override // net.metaquotes.metatrader4.ui.trade.widgets.TradeTableRowView.a
        public void c(int i, int[] iArr) {
            if (i == 0) {
                iArr[0] = 16;
                iArr[1] = 8;
            } else if (i == 1) {
                iArr[0] = 8;
                iArr[1] = 0;
            } else {
                iArr[0] = 0;
                iArr[1] = 16;
            }
        }

        @Override // net.metaquotes.metatrader4.ui.trade.widgets.TradeTableRowView.a
        public int f(int i) {
            return i == 0 ? 3 : 5;
        }

        @Override // net.metaquotes.metatrader4.ui.trade.widgets.TradeTableRowView.a
        public float g(int i) {
            return b[i];
        }
    }

    public jr2(Context context) {
        super(context);
        this.D = false;
        setupUI(context);
    }

    public static boolean s(int i) {
        return i == b.b.length - 1;
    }

    public static boolean t(int i) {
        return i == 6;
    }

    public static boolean u(int i) {
        return i == 7;
    }

    @Override // net.metaquotes.metatrader4.ui.trade.widgets.TradeTableRowView, android.view.View
    protected void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        setMeasuredDimension(getMeasuredWidth(), (int) of1.b(32.0f));
    }

    @Override // android.view.View
    public void setTag(Object obj) {
        super.setTag(obj);
        w();
    }

    protected void setupUI(Context context) {
        Resources resources = context == null ? null : context.getResources();
        if (resources != null) {
            E = resources.getColor(R.color.trade_blue);
            F = resources.getColor(R.color.trade_red);
            I = resources.getColor(R.color.trade_gray);
            G = resources.getColor(R.color.indicator_red);
            H = resources.getColor(R.color.indicator_green);
            J = resources.getColor(R.color.text_color_default);
            K = resources.getColor(R.color.dash_gray);
        }
        setAdapter(new a());
    }

    public void v() {
        this.D = true;
    }

    public void w() {
        this.A = new String[12];
        Object tag = getTag();
        if (tag instanceof TradeRecord) {
            TradeRecord tradeRecord = (TradeRecord) tag;
            boolean z = tradeRecord.e <= 5;
            this.A[0] = String.valueOf(tradeRecord.c);
            this.A[1] = yn2.e(tradeRecord.i);
            this.A[2] = tradeRecord.b();
            this.A[3] = z ? yn2.s(tradeRecord.f, true) : "";
            String[] strArr = this.A;
            strArr[4] = z ? tradeRecord.a : "";
            strArr[5] = z ? e(tradeRecord.m, tradeRecord.b) : "";
            this.A[6] = z ? e(tradeRecord.g, tradeRecord.b) : "";
            this.A[7] = z ? e(tradeRecord.h, tradeRecord.b) : "";
            this.A[8] = (z && this.D) ? yn2.e(tradeRecord.j) : "";
            this.A[9] = z ? e(tradeRecord.n, tradeRecord.b) : "";
            this.A[10] = z ? tradeRecord.d() ? TradeTableRowView.B : yn2.h(tradeRecord.p) : tradeRecord.d;
            this.A[11] = tradeRecord.d() ? TradeTableRowView.B : yn2.h(tradeRecord.l);
        }
        invalidate();
    }
}
