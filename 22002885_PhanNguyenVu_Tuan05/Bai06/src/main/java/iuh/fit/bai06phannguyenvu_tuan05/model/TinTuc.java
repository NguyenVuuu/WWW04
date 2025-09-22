package iuh.fit.bai06phannguyenvu_tuan05.model;

import lombok.*;

@Setter
@Getter
@ToString
@AllArgsConstructor
@NoArgsConstructor
public class TinTuc {
    private int matt;
    private String tieude;
    private String noidungtt;
    private String lienket;
    private int madm;

    public TinTuc(String tieude, String noidungtt, String lienket, int madm) {
        this.tieude = tieude;
        this.noidungtt = noidungtt;
        this.lienket = lienket;
        this.madm = madm;
    }
}
