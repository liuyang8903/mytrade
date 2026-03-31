package com.google.android.gms.measurement.internal;

import java.util.BitSet;
import java.util.Map;
import java.util.Set;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
final class b extends t8 {
    private String d;
    private Set e;
    private Map f;
    private Long g;
    private Long h;

    b(d9 d9Var) {
        super(d9Var);
    }

    private final r9 n(Integer num) {
        if (this.f.containsKey(num)) {
            return (r9) this.f.get(num);
        }
        r9 r9Var = new r9(this, this.d, null);
        this.f.put(num, r9Var);
        return r9Var;
    }

    private final boolean o(int i, int i2) {
        BitSet bitSet;
        r9 r9Var = (r9) this.f.get(Integer.valueOf(i));
        if (r9Var == null) {
            return false;
        }
        bitSet = r9Var.d;
        return bitSet.get(i2);
    }

    @Override // com.google.android.gms.measurement.internal.t8
    protected final boolean l() {
        return false;
    }

    /* JADX WARN: Can't wrap try/catch for region: R(12:0|1|(2:2|(2:4|(2:6|7)(1:543))(2:544|545))|8|(3:10|11|12)|16|(15:(7:19|20|21|22|23|(19:(7:25|26|27|28|(1:30)(3:518|(1:520)(1:522)|521)|31|(1:34)(1:33))|35|36|37|38|39|40|(2:42|43)(3:474|(6:475|476|477|478|479|(1:482)(1:481))|483)|44|(5:280|(11:282|283|284|285|286|(1:(4:288|(1:290)|291|292))(1:457)|295|296|(3:390|(6:393|(2:452|453)(2:397|(4:403|404|(7:406|(4:409|(2:411|412)(1:414)|413|407)|415|416|(4:419|(3:421|422|423)(1:425)|424|417)|426|427)(6:431|(4:434|(2:436|437)(1:439)|438|432)|440|441|(4:444|(2:446|447)(1:449)|448|442)|450)|428)(4:399|400|401|402))|429|430|402|391)|455)|298|299)(1:473)|300|(11:303|(3:307|(4:310|(5:312|313|(1:315)(1:319)|316|317)(1:320)|318|308)|321)|322|323|(3:327|(4:330|(3:335|336|337)|338|328)|341)|342|(3:344|(6:347|(2:349|(3:351|352|353))(1:356)|354|355|353|345)|357)|358|(3:367|(8:370|(1:372)|373|(1:375)|376|(2:378|379)(1:381)|380|368)|382)|383|301)|389)|46|47|(3:49|(4:52|(10:54|55|(1:57)(1:144)|58|(9:60|61|62|63|64|65|66|67|(4:69|(10:70|71|72|73|74|75|76|(1:78)|79|80)|83|84)(4:123|124|122|84))(1:143)|85|(4:88|(3:106|107|108)(6:90|91|(2:92|(2:94|(1:96)(2:97|98))(2:104|105))|(1:100)|101|102)|103|86)|109|110|111)(1:145)|112|50)|146)|147|(3:149|(6:152|(6:154|155|156|157|158|(3:(9:160|161|162|163|164|(3:166|167|168)(1:229)|169|170|(1:173)(1:172))|174|175)(4:236|237|225|175))(1:253)|176|(2:177|(2:179|(3:216|217|218)(8:181|(2:182|(4:184|(4:186|(1:188)(1:212)|189|190)(1:213)|191|(1:1)(2:195|(1:197)(2:198|199)))(2:214|215))|206|(1:208)(1:210)|209|201|202|203))(0))|219|150)|254)|255|(10:258|259|260|261|262|263|265|(3:267|268|269)(1:271)|270|256)|278|279)|527)|39|40|(0)(0)|44|(0)|46|47|(0)|147|(0)|255|(1:256)|278|279)|542|36|37|38|(5:(0)|(0)|(0)|(0)|(0))) */
    /* JADX WARN: Can't wrap try/catch for region: R(15:(7:19|20|21|22|23|(19:(7:25|26|27|28|(1:30)(3:518|(1:520)(1:522)|521)|31|(1:34)(1:33))|35|36|37|38|39|40|(2:42|43)(3:474|(6:475|476|477|478|479|(1:482)(1:481))|483)|44|(5:280|(11:282|283|284|285|286|(1:(4:288|(1:290)|291|292))(1:457)|295|296|(3:390|(6:393|(2:452|453)(2:397|(4:403|404|(7:406|(4:409|(2:411|412)(1:414)|413|407)|415|416|(4:419|(3:421|422|423)(1:425)|424|417)|426|427)(6:431|(4:434|(2:436|437)(1:439)|438|432)|440|441|(4:444|(2:446|447)(1:449)|448|442)|450)|428)(4:399|400|401|402))|429|430|402|391)|455)|298|299)(1:473)|300|(11:303|(3:307|(4:310|(5:312|313|(1:315)(1:319)|316|317)(1:320)|318|308)|321)|322|323|(3:327|(4:330|(3:335|336|337)|338|328)|341)|342|(3:344|(6:347|(2:349|(3:351|352|353))(1:356)|354|355|353|345)|357)|358|(3:367|(8:370|(1:372)|373|(1:375)|376|(2:378|379)(1:381)|380|368)|382)|383|301)|389)|46|47|(3:49|(4:52|(10:54|55|(1:57)(1:144)|58|(9:60|61|62|63|64|65|66|67|(4:69|(10:70|71|72|73|74|75|76|(1:78)|79|80)|83|84)(4:123|124|122|84))(1:143)|85|(4:88|(3:106|107|108)(6:90|91|(2:92|(2:94|(1:96)(2:97|98))(2:104|105))|(1:100)|101|102)|103|86)|109|110|111)(1:145)|112|50)|146)|147|(3:149|(6:152|(6:154|155|156|157|158|(3:(9:160|161|162|163|164|(3:166|167|168)(1:229)|169|170|(1:173)(1:172))|174|175)(4:236|237|225|175))(1:253)|176|(2:177|(2:179|(3:216|217|218)(8:181|(2:182|(4:184|(4:186|(1:188)(1:212)|189|190)(1:213)|191|(1:1)(2:195|(1:197)(2:198|199)))(2:214|215))|206|(1:208)(1:210)|209|201|202|203))(0))|219|150)|254)|255|(10:258|259|260|261|262|263|265|(3:267|268|269)(1:271)|270|256)|278|279)|527)|39|40|(0)(0)|44|(0)|46|47|(0)|147|(0)|255|(1:256)|278|279) */
    /* JADX WARN: Code restructure failed: missing block: B:121:0x077b, code lost:
    
        if (r5 != null) goto L293;
     */
    /* JADX WARN: Code restructure failed: missing block: B:200:0x0a35, code lost:
    
        if (r12 != false) goto L510;
     */
    /* JADX WARN: Code restructure failed: missing block: B:224:0x0914, code lost:
    
        if (r13 != null) goto L369;
     */
    /* JADX WARN: Code restructure failed: missing block: B:461:0x02e7, code lost:
    
        if (r6 == null) goto L134;
     */
    /* JADX WARN: Code restructure failed: missing block: B:509:0x01b5, code lost:
    
        r0 = e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:510:0x01b6, code lost:
    
        r17 = r2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:511:0x01b8, code lost:
    
        r18 = "data";
     */
    /* JADX WARN: Code restructure failed: missing block: B:513:0x0226, code lost:
    
        r0 = e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:514:0x0227, code lost:
    
        r17 = r2;
        r18 = "data";
        r19 = "audience_id";
     */
    /* JADX WARN: Code restructure failed: missing block: B:515:0x0231, code lost:
    
        r7 = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:516:0x0224, code lost:
    
        r0 = th;
     */
    /* JADX WARN: Code restructure failed: missing block: B:517:0x022e, code lost:
    
        r5 = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:531:0x016a, code lost:
    
        if (r5 == null) goto L44;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:149:0x0820  */
    /* JADX WARN: Removed duplicated region for block: B:258:0x0a5c  */
    /* JADX WARN: Removed duplicated region for block: B:280:0x0259  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x01a4 A[Catch: all -> 0x01b2, SQLiteException -> 0x01b5, TRY_LEAVE, TryCatch #15 {all -> 0x01b2, blocks: (B:40:0x019e, B:42:0x01a4, B:474:0x01be, B:475:0x01c3, B:477:0x01cd, B:478:0x01dd, B:479:0x0209, B:492:0x01ec, B:497:0x01fc, B:500:0x0202, B:486:0x0232), top: B:39:0x019e }] */
    /* JADX WARN: Removed duplicated region for block: B:467:0x0443  */
    /* JADX WARN: Removed duplicated region for block: B:474:0x01be A[Catch: all -> 0x01b2, SQLiteException -> 0x01b5, TRY_ENTER, TryCatch #15 {all -> 0x01b2, blocks: (B:40:0x019e, B:42:0x01a4, B:474:0x01be, B:475:0x01c3, B:477:0x01cd, B:478:0x01dd, B:479:0x0209, B:492:0x01ec, B:497:0x01fc, B:500:0x0202, B:486:0x0232), top: B:39:0x019e }] */
    /* JADX WARN: Removed duplicated region for block: B:488:0x0249  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x05f4  */
    /* JADX WARN: Removed duplicated region for block: B:536:0x016f  */
    /* JADX WARN: Type inference failed for: r11v1 */
    /* JADX WARN: Type inference failed for: r11v12 */
    /* JADX WARN: Type inference failed for: r11v15 */
    /* JADX WARN: Type inference failed for: r11v2, types: [java.lang.Object, java.util.Map] */
    /* JADX WARN: Type inference failed for: r5v49, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r5v50, types: [android.database.sqlite.SQLiteDatabase] */
    /* JADX WARN: Type inference failed for: r5v6 */
    /* JADX WARN: Type inference failed for: r5v7, types: [android.database.Cursor] */
    /* JADX WARN: Type inference failed for: r5v8 */
    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    final java.util.List m(java.lang.String r40, java.util.List r41, java.util.List r42, java.lang.Long r43, java.lang.Long r44) {
        /*
            Method dump skipped, instructions count: 2794
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.measurement.internal.b.m(java.lang.String, java.util.List, java.util.List, java.lang.Long, java.lang.Long):java.util.List");
    }
}
