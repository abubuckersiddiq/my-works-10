package animal_zoo;

public class zoo {
	animal ref;//going to be upcast
	public void addanimal(animal ref)
	{
		if(isZooEmpty())
		{
			this.ref = ref;
			System.out.println("animal is being added to the zoo.");
		}
		else {
			System.out.println("it is already empty");
		}
		
	}
	
	
	public void removeanimal()
	{
		if(!isZooEmpty())
		{
			ref = null;
			System.out.println("animal is being removed from the zoo");
		}
		else {
			System.out.println("it is already been empty");
		}
	}
	
	
	public boolean isZooEmpty() {
		return ref == null ? true : false;
	}
	
	
	public void itsounds() {
		if(ref instanceof lion ) 
		{
			lion lion = (lion) ref;
			lion.animalSound();
		}
		else if(ref instanceof elephant ) 
		{
			elephant ele = (elephant) ref;
			ele.animalSound();
		}
		
		else if(ref instanceof panther)
		{
			panther pan = (panther) ref;
			pan.animalSound();
		}
		
		else {
			ref.animalSound();
		}
		
		
	}



		
	}
	
	
	

