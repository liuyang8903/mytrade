package defpackage;

import android.os.Bundle;
import net.metaquotes.metatrader4.types.IndicatorInfo;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public class v31 extends m71 {
    public v31(String str, int i, IndicatorInfo indicatorInfo) {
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

    public v31(Bundle bundle) {
        super(bundle);
    }
}
