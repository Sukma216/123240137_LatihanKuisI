/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package kopikita;

/**
 *
 * @author USER
 */
public class KopiReguler extends PesananKopi {
    public KopiReguler(double hargaDasar) throws DataPesananTidakValidException{
        super("Kopi Reguler", hargaDasar);
    }
    @Override
    public double hitungTotalHarga(){
    return hargaDasar;
    }
}
