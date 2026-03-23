package defpackage;

import android.os.Bundle;
import net.metaquotes.metatrader4.types.ObjectInfo;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public class lp1 extends q21 {
    public lp1(ObjectInfo objectInfo) {
        super(new Bundle());
        if (objectInfo != null) {
            this.d.putSerializable("OBJECT_INFO", objectInfo);
        }
    }

    public ObjectInfo k() {
        return (ObjectInfo) this.d.getSerializable("OBJECT_INFO");
    }

    public lp1(Bundle bundle) {
        super(bundle);
    }
}
