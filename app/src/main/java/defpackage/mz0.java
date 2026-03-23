package defpackage;

import android.os.Bundle;
import net.metaquotes.metatrader4.types.IndicatorInfo;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public class mz0 extends q21 {
    public mz0(String str, int i, IndicatorInfo indicatorInfo) {
        this(new Bundle());
        this.d.putString("INDICATOR_NAME", str);
        this.d.putInt("WINDOW_INDEX", i);
        if (indicatorInfo != null) {
            this.d.putSerializable("INDICATOR_INFO", indicatorInfo);
        }
    }

    public int k() {
        return this.d.getInt("INDICATOR_INDEX", -1);
    }

    public IndicatorInfo l() {
        return (IndicatorInfo) this.d.getSerializable("INDICATOR_INFO");
    }

    public String m() {
        return this.d.getString("INDICATOR_NAME");
    }

    public int n() {
        return this.d.getInt("WINDOW_INDEX", -1);
    }

    public mz0(Bundle bundle) {
        super(bundle);
    }
}
