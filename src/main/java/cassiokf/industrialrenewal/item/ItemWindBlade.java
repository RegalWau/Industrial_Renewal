package cassiokf.industrialrenewal.item;

import cassiokf.industrialrenewal.config.IRConfig;
import net.minecraft.creativetab.CreativeTabs;
import net.minecraft.item.ItemStack;

public class ItemWindBlade extends ItemBase
{
    private static final int MAX_DAMAGE = IRConfig.MainConfig.Main.ironBladeDurability;

    public ItemWindBlade(String name, CreativeTabs tab)
    {
        super(name, tab);
        setMaxDamage(MAX_DAMAGE);
        maxStackSize = 1;
    }
    @Override
    public boolean hasContainerItem(ItemStack stack)
    {
        return true;
    }
    

    public static ItemStack copyStack(ItemStack stack, int n)
    {
        return new ItemStack(stack.getItem(), n, stack.getItemDamage());
    }

    @Override
    public ItemStack getContainerItem(ItemStack stack)
    {
        int dmg = stack.getItemDamage();
        if (dmg == MAX_DAMAGE)
        {
            return new ItemStack(stack.getItem(), 0, MAX_DAMAGE);
        }
        ItemStack tr = copyStack(stack, 1);
        tr.setItemDamage(dmg + 1);
        return tr;
    }
}
